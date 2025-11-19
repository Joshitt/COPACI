package dao;

import config.DatabaseConnection;
import modelos.Expediente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpedienteDAO
{

    // ============================================================
    // SQL
    // ============================================================
    private static final String INSERT_SQL
            = "INSERT INTO expediente (id_ciudadano, periodo_inicio, periodo_fin) "
            + "VALUES (?, ?, ?)";

    private static final String UPDATE_SQL
            = "UPDATE expediente SET periodo_inicio=?, periodo_fin=? "
            + "WHERE id_expediente=?";

    private static final String DELETE_SQL
            = "DELETE FROM expediente WHERE id_expediente=?";

    private static final String SELECT_BY_ID
            = "SELECT * FROM expediente WHERE id_expediente=?";

    private static final String SELECT_BY_CIUDADANO
            = "SELECT * FROM expediente WHERE id_ciudadano=?";

    private static final String SELECT_ALL
            = "SELECT * FROM expediente";

    // ============================================================
    // INSERTAR
    // ============================================================
    public void insertar(Expediente e) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(
                INSERT_SQL,
                Statement.RETURN_GENERATED_KEYS))
        {

            ps.setInt(1, e.getIdCiudadano());
            ps.setInt(2, e.getPeriodoInicio());
            ps.setInt(3, e.getPeriodoFin());

            ps.executeUpdate();

            // Obtener ID generado
            try (ResultSet rs = ps.getGeneratedKeys())
            {
                if (rs.next())
                {
                    e.setIdExpediente(rs.getInt(1));
                }
            }
        }
    }

    // ============================================================
    // ACTUALIZAR
    // ============================================================
    public void actualizar(Expediente e) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL))
        {

            ps.setInt(1, e.getPeriodoInicio());
            ps.setInt(2, e.getPeriodoFin());
            ps.setInt(3, e.getIdExpediente());

            ps.executeUpdate();
        }
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    public void eliminar(int idExpediente) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL))
        {

            ps.setInt(1, idExpediente);
            ps.executeUpdate();
        }
    }

    // ============================================================
    // BUSCAR POR ID
    // ============================================================
    public Expediente buscarPorId(int idExpediente) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID))
        {

            ps.setInt(1, idExpediente);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return mapExpediente(rs);
                }
            }
        }
        return null;
    }

    // ============================================================
    // BUSCAR POR CIUDADANO
    // ============================================================
    public Expediente buscarPorCiudadano(int idCiudadano) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_CIUDADANO))
        {

            ps.setInt(1, idCiudadano);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return mapExpediente(rs);
                }
            }
        }
        return null;
    }

    // ============================================================
    // LISTAR TODOS
    // ============================================================
    public List<Expediente> listarTodos() throws SQLException
    {

        List<Expediente> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_ALL); ResultSet rs = ps.executeQuery())
        {

            while (rs.next())
            {
                lista.add(mapExpediente(rs));
            }
        }
        return lista;
    }

    // ============================================================
    // MAPEAR ResultSet → Objeto
    // ============================================================
    private Expediente mapExpediente(ResultSet rs) throws SQLException
    {

        Expediente e = new Expediente();

        e.setIdExpediente(rs.getInt("id_expediente"));
        e.setIdCiudadano(rs.getInt("id_ciudadano"));
        e.setPeriodoInicio(rs.getInt("periodo_inicio"));
        e.setPeriodoFin(rs.getInt("periodo_fin"));

        return e;
    }
}
