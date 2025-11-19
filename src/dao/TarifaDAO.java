package dao;

import config.DatabaseConnection;
import modelos.Tarifa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarifaDAO {

    // ===============================================================
    // SQL BASE
    // ===============================================================

    private static final String INSERT_SQL =
        "INSERT INTO tarifa (anio, categoria, cooperacion_anual, faena) " +
        "VALUES (?, ?, ?, ?)";

    private static final String UPDATE_SQL =
        "UPDATE tarifa SET cooperacion_anual=?, faena=? WHERE id_tarifa=?";

    private static final String DELETE_SQL =
        "DELETE FROM tarifa WHERE id_tarifa=?";

    private static final String SELECT_BY_ID =
        "SELECT * FROM tarifa WHERE id_tarifa=?";

    private static final String SELECT_BY_ANIO_CATEGORIA =
        "SELECT * FROM tarifa WHERE anio=? AND categoria=?";

    private static final String SELECT_BY_ANIO =
        "SELECT * FROM tarifa WHERE anio=?";

    private static final String SELECT_ALL =
        "SELECT * FROM tarifa ORDER BY anio ASC";

    private static final String SELECT_MAX_ANIO =
        "SELECT MAX(anio) AS ultimo FROM tarifa WHERE categoria=?";


    // ===============================================================
    // INSERTAR
    // ===============================================================
    public void insertar(Tarifa t) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, t.getAnio());
            ps.setString(2, t.getCategoria());
            ps.setDouble(3, t.getCooperacionAnual());
            ps.setDouble(4, t.getFaena());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) t.setIdTarifa(rs.getInt(1));
            }
        }
    }


    // ===============================================================
    // ACTUALIZAR
    // ===============================================================
    public void actualizar(Tarifa t) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setDouble(1, t.getCooperacionAnual());
            ps.setDouble(2, t.getFaena());
            ps.setInt(3, t.getIdTarifa());

            ps.executeUpdate();
        }
    }


    // ===============================================================
    // ELIMINAR
    // ===============================================================
    public void eliminar(int idTarifa) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idTarifa);
            ps.executeUpdate();
        }
    }


    // ===============================================================
    // BUSCAR POR ID
    // ===============================================================
    public Tarifa buscarPorId(int idTarifa) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, idTarifa);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapTarifa(rs);
            }
        }

        return null;
    }


    // ===============================================================
    // BUSCAR TARIFA POR AÑO Y CATEGORÍA (Clave para COPACI)
    // ===============================================================
    public Tarifa buscarPorAnioCategoria(int anio, String categoria) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ANIO_CATEGORIA)) {

            ps.setInt(1, anio);
            ps.setString(2, categoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapTarifa(rs);
            }
        }

        return null;
    }


    // ===============================================================
    // LISTAR TODAS LAS TARIFAS DE UN AÑO
    // ===============================================================
    public List<Tarifa> listarPorAnio(int anio) throws SQLException {

        List<Tarifa> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ANIO)) {

            ps.setInt(1, anio);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapTarifa(rs));
            }
        }

        return lista;
    }


    // ===============================================================
    // LISTAR TODAS LAS TARIFAS
    // ===============================================================
    public List<Tarifa> listarTodas() throws SQLException {

        List<Tarifa> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) lista.add(mapTarifa(rs));
        }

        return lista;
    }


    // ===============================================================
    // OBTENER ÚLTIMO AÑO REGISTRADO PARA UNA CATEGORÍA
    // (útil cuando falte información y se deba extrapolar)
    // ===============================================================
    public Integer obtenerUltimoAnio(String categoria) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_MAX_ANIO)) {

            ps.setString(1, categoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("ultimo");
            }
        }

        return null;
    }


    // ===============================================================
    // MAPEO BD → OBJETO
    // ===============================================================
    private Tarifa mapTarifa(ResultSet rs) throws SQLException {

        Tarifa t = new Tarifa();

        t.setIdTarifa(rs.getInt("id_tarifa"));
        t.setAnio(rs.getInt("anio"));
        t.setCategoria(rs.getString("categoria"));
        t.setCooperacionAnual(rs.getDouble("cooperacion_anual"));
        t.setFaena(rs.getDouble("faena"));

        return t;
    }
}
