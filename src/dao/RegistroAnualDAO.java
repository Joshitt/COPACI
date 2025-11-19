package dao;

import config.DatabaseConnection;
import modelos.RegistroAnual;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroAnualDAO
{

    // ============================================================
    // INSERTAR
    // ============================================================
    private static final String INSERT_SQL
            = "INSERT INTO registro_anual ("
            + "id_expediente, anio, "
            + "faena_e, faena_f, faena_m1, faena_a, faena_m2, faena_j1, faena_j2, faena_a2, faena_s, faena_o, faena_n, faena_d, "
            + "asamblea_i, asamblea_ii, asamblea_iii, asamblea_iv, "
            + "cooperacion_castillo, cooperacion_musica, cooperacion_otras, "
            + "carros, gamino"
            + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    // ============================================================
    // ACTUALIZAR
    // ============================================================
    private static final String UPDATE_SQL
            = "UPDATE registro_anual SET "
            + "faena_e=?, faena_f=?, faena_m1=?, faena_a=?, faena_m2=?, faena_j1=?, faena_j2=?, faena_a2=?, faena_s=?, faena_o=?, faena_n=?, faena_d=?, "
            + "asamblea_i=?, asamblea_ii=?, asamblea_iii=?, asamblea_iv=?, "
            + "cooperacion_castillo=?, cooperacion_musica=?, cooperacion_otras=?, "
            + "carros=?, gamino=? "
            + "WHERE id_registro=?";

    // ============================================================
    // ELIMINAR
    // ============================================================
    private static final String DELETE_SQL
            = "DELETE FROM registro_anual WHERE id_registro=?";

    // ============================================================
    // SELECT
    // ============================================================
    private static final String SELECT_BY_ANIO =
        "SELECT * FROM registro_anual WHERE anio=? ORDER BY id_expediente ASC";

    private static final String SELECT_BY_ID
            = "SELECT * FROM registro_anual WHERE id_registro=?";

    private static final String SELECT_BY_EXPEDIENTE
            = "SELECT * FROM registro_anual WHERE id_expediente=? ORDER BY anio ASC";

    private static final String SELECT_BY_EXPEDIENTE_ANIO
            = "SELECT * FROM registro_anual WHERE id_expediente=? AND anio=?";

    private static final String SELECT_BY_CIUDADANO_ANIO
            = "SELECT r.* FROM registro_anual r "
            + "JOIN expediente e ON r.id_expediente = e.id_expediente "
            + "WHERE e.id_ciudadano=? AND r.anio=?";
    
    

    // ============================================================
    // INSERTAR
    // ============================================================
    public void insertar(RegistroAnual r) throws SQLException
    {
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS))
        {

            ps.setInt(1, r.getIdExpediente());
            ps.setInt(2, r.getAnio());

            ps.setBoolean(3, r.isFaena_e());
            ps.setBoolean(4, r.isFaena_f());
            ps.setBoolean(5, r.isFaena_m1());
            ps.setBoolean(6, r.isFaena_a());
            ps.setBoolean(7, r.isFaena_m2());
            ps.setBoolean(8, r.isFaena_j1());
            ps.setBoolean(9, r.isFaena_j2());
            ps.setBoolean(10, r.isFaena_a2());
            ps.setBoolean(11, r.isFaena_s());
            ps.setBoolean(12, r.isFaena_o());
            ps.setBoolean(13, r.isFaena_n());
            ps.setBoolean(14, r.isFaena_d());

            ps.setBoolean(15, r.isAsamblea_i());
            ps.setBoolean(16, r.isAsamblea_ii());
            ps.setBoolean(17, r.isAsamblea_iii());
            ps.setBoolean(18, r.isAsamblea_iv());

            ps.setBoolean(19, r.isCooperacion_castillo());
            ps.setBoolean(20, r.isCooperacion_musica());
            ps.setBoolean(21, r.isCooperacion_otras());

            ps.setInt(22, r.getCarros());
            ps.setBoolean(23, r.isGamino());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys())
            {
                if (rs.next())
                {
                    r.setIdRegistro(rs.getInt(1));
                }
            }
        }
    }

    // ============================================================
    // ACTUALIZAR
    // ============================================================
    public void actualizar(RegistroAnual r) throws SQLException
    {
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL))
        {

            ps.setBoolean(1, r.isFaena_e());
            ps.setBoolean(2, r.isFaena_f());
            ps.setBoolean(3, r.isFaena_m1());
            ps.setBoolean(4, r.isFaena_a());
            ps.setBoolean(5, r.isFaena_m2());
            ps.setBoolean(6, r.isFaena_j1());
            ps.setBoolean(7, r.isFaena_j2());
            ps.setBoolean(8, r.isFaena_a2());
            ps.setBoolean(9, r.isFaena_s());
            ps.setBoolean(10, r.isFaena_o());
            ps.setBoolean(11, r.isFaena_n());
            ps.setBoolean(12, r.isFaena_d());

            ps.setBoolean(13, r.isAsamblea_i());
            ps.setBoolean(14, r.isAsamblea_ii());
            ps.setBoolean(15, r.isAsamblea_iii());
            ps.setBoolean(16, r.isAsamblea_iv());

            ps.setBoolean(17, r.isCooperacion_castillo());
            ps.setBoolean(18, r.isCooperacion_musica());
            ps.setBoolean(19, r.isCooperacion_otras());

            ps.setInt(20, r.getCarros());
            ps.setBoolean(21, r.isGamino());

            ps.setInt(22, r.getIdRegistro());

            ps.executeUpdate();
        }
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    public void eliminar(int idRegistro) throws SQLException
    {
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL))
        {

            ps.setInt(1, idRegistro);
            ps.executeUpdate();
        }
    }

    // ============================================================
    // BUSCAR POR ID
    // ============================================================
    public RegistroAnual buscarPorId(int idRegistro) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID))
        {

            ps.setInt(1, idRegistro);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return mapRegistro(rs);
                }
            }
        }

        return null;
    }

    // ============================================================
    // BUSCAR REGISTRO POR CIUDADANO Y AÑO
    // ============================================================
    public RegistroAnual buscarPorCiudadanoYAnio(int idCiudadano, int anio) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_CIUDADANO_ANIO))
        {

            ps.setInt(1, idCiudadano);
            ps.setInt(2, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return mapRegistro(rs);
                }
            }
        }

        return null;
    }

    // ============================================================
    // LISTAR POR EXPEDIENTE
    // ============================================================
    public List<RegistroAnual> listarPorExpediente(int idExpediente) throws SQLException
    {

        List<RegistroAnual> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_EXPEDIENTE))
        {

            ps.setInt(1, idExpediente);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(mapRegistro(rs));
                }
            }
        }

        return lista;
    }

    // ============================================================
    // MAPEO ResultSet → OBJETO
    // ============================================================
    private RegistroAnual mapRegistro(ResultSet rs) throws SQLException
    {

        RegistroAnual r = new RegistroAnual();

        r.setIdRegistro(rs.getInt("id_registro"));
        r.setIdExpediente(rs.getInt("id_expediente"));
        r.setAnio(rs.getInt("anio"));

        r.setFaena_e(rs.getBoolean("faena_e"));
        r.setFaena_f(rs.getBoolean("faena_f"));
        r.setFaena_m1(rs.getBoolean("faena_m1"));
        r.setFaena_a(rs.getBoolean("faena_a"));
        r.setFaena_m2(rs.getBoolean("faena_m2"));
        r.setFaena_j1(rs.getBoolean("faena_j1"));
        r.setFaena_j2(rs.getBoolean("faena_j2"));
        r.setFaena_a2(rs.getBoolean("faena_a2"));
        r.setFaena_s(rs.getBoolean("faena_s"));
        r.setFaena_o(rs.getBoolean("faena_o"));
        r.setFaena_n(rs.getBoolean("faena_n"));
        r.setFaena_d(rs.getBoolean("faena_d"));

        r.setAsamblea_i(rs.getBoolean("asamblea_i"));
        r.setAsamblea_ii(rs.getBoolean("asamblea_ii"));
        r.setAsamblea_iii(rs.getBoolean("asamblea_iii"));
        r.setAsamblea_iv(rs.getBoolean("asamblea_iv"));

        r.setCooperacion_castillo(rs.getBoolean("cooperacion_castillo"));
        r.setCooperacion_musica(rs.getBoolean("cooperacion_musica"));
        r.setCooperacion_otras(rs.getBoolean("cooperacion_otras"));

        r.setCarros(rs.getInt("carros"));
        r.setGamino(rs.getBoolean("gamino"));

        return r;
    }
    // ============================================================
// LISTAR REGISTROS POR AÑO
// ============================================================

    public List<RegistroAnual> listarPorAnio(int anio) throws SQLException
    {

        List<RegistroAnual> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_ANIO))
        {

            ps.setInt(1, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(mapRegistro(rs));
                }
            }
        }

        return lista;
    }

}
