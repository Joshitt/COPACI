package dao;

import config.DatabaseConnection;
import modelos.Pago;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO
{

    // ---------------------------------------------------------
    // SQL base
    // ---------------------------------------------------------
    private static final String INSERT_SQL
            = "INSERT INTO pago (id_ciudadano, tipo, concepto, monto, fecha_pago, anio_aplica) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String UPDATE_SQL
            = "UPDATE pago SET id_ciudadano=?, tipo=?, concepto=?, monto=?, fecha_pago=?, anio_aplica=? "
            + "WHERE id_pago=?";

    private static final String DELETE_SQL
            = "DELETE FROM pago WHERE id_pago=?";

    private static final String SELECT_BY_ID
            = "SELECT * FROM pago WHERE id_pago=?";

    private static final String SELECT_BY_CIUDADANO
            = "SELECT * FROM pago WHERE id_ciudadano=? ORDER BY fecha_pago DESC";

    private static final String SELECT_BY_CIUDADANO_ANIO
            = "SELECT * FROM pago WHERE id_ciudadano=? AND anio_aplica=? ORDER BY fecha_pago DESC";

    private static final String SELECT_BY_FECHAS
            = "SELECT * FROM pago WHERE fecha_pago BETWEEN ? AND ? ORDER BY fecha_pago";

    private static final String SUM_BY_CIUDADANO
            = "SELECT SUM(monto) AS total FROM pago WHERE id_ciudadano=?";

    private static final String SUM_BY_CIUDADANO_ANIO
            = "SELECT SUM(monto) AS total FROM pago WHERE id_ciudadano=? AND anio_aplica=?";
    private static final String COUNT_BY_ANIO
            = "SELECT COUNT(*) AS total FROM pago WHERE anio_aplica=?";

    private static final String SUM_BY_ANIO
            = "SELECT SUM(monto) AS total FROM pago WHERE anio_aplica=?";

    // =========================================================
    // INSERTAR
    // =========================================================
    public void insertar(Pago p) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS))
        {

            ps.setInt(1, p.getIdCiudadano());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getConcepto());
            ps.setDouble(4, p.getMonto());
            ps.setDate(5, p.getFechaPago());
            ps.setInt(6, p.getAnioAplica());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys())
            {
                if (rs.next())
                {
                    p.setIdPago(rs.getInt(1));
                }
            }
        }
    }

    // =========================================================
    // ACTUALIZAR
    // =========================================================
    public void actualizar(Pago p) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL))
        {

            ps.setInt(1, p.getIdCiudadano());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getConcepto());
            ps.setDouble(4, p.getMonto());
            ps.setDate(5, p.getFechaPago());
            ps.setInt(6, p.getAnioAplica());
            ps.setInt(7, p.getIdPago());

            ps.executeUpdate();
        }
    }

    // =========================================================
    // ELIMINAR
    // =========================================================
    public void eliminar(int idPago) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL))
        {

            ps.setInt(1, idPago);
            ps.executeUpdate();
        }
    }

    // =========================================================
    // BUSCAR POR ID
    // =========================================================
    public Pago buscarPorId(int idPago) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID))
        {

            ps.setInt(1, idPago);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return mapPago(rs);
                }
            }
        }
        return null;
    }

    // =========================================================
    // LISTAR POR CIUDADANO
    // =========================================================
    public List<Pago> listarPorCiudadano(int idCiudadano) throws SQLException
    {

        List<Pago> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_CIUDADANO))
        {

            ps.setInt(1, idCiudadano);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(mapPago(rs));
                }
            }
        }

        return lista;
    }

    // =========================================================
    // LISTAR POR CIUDADANO Y AÑO APLICA
    // =========================================================
    public List<Pago> listarPorCiudadanoYAnio(int idCiudadano, int anio) throws SQLException
    {

        List<Pago> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_CIUDADANO_ANIO))
        {

            ps.setInt(1, idCiudadano);
            ps.setInt(2, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(mapPago(rs));
                }
            }
        }

        return lista;
    }

    // =========================================================
    // LISTAR PAGOS POR RANGO DE FECHAS (para reportes)
    // =========================================================
    public List<Pago> listarPorRangoFechas(Date desde, Date hasta) throws SQLException
    {

        List<Pago> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_FECHAS))
        {

            ps.setDate(1, desde);
            ps.setDate(2, hasta);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(mapPago(rs));
                }
            }
        }

        return lista;
    }

    // =========================================================
    // SUMAR PAGOS POR CIUDADANO (total histórico)
    // =========================================================
    public double sumarPagosPorCiudadano(int idCiudadano) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SUM_BY_CIUDADANO))
        {

            ps.setInt(1, idCiudadano);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getDouble("total");
                }
            }
        }

        return 0.0;
    }

    // =========================================================
    // SUMAR PAGOS POR CIUDADANO Y AÑO
    // =========================================================
    public double sumarPagosPorCiudadanoYAnio(int idCiudadano, int anio) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SUM_BY_CIUDADANO_ANIO))
        {

            ps.setInt(1, idCiudadano);
            ps.setInt(2, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getDouble("total");
                }
            }
        }

        return 0.0;
    }

    // =========================================================
    // MAPEO BD → OBJETO Pago
    // =========================================================
    private Pago mapPago(ResultSet rs) throws SQLException
    {

        Pago p = new Pago();

        p.setIdPago(rs.getInt("id_pago"));
        p.setIdCiudadano(rs.getInt("id_ciudadano"));
        p.setTipo(rs.getString("tipo"));
        p.setConcepto(rs.getString("concepto"));
        p.setMonto(rs.getDouble("monto"));
        p.setFechaPago(rs.getDate("fecha_pago"));
        p.setAnioAplica(rs.getInt("anio_aplica"));

        return p;
    }
    // =========================================================
// CONTAR PAGOS DE TODO EL SISTEMA POR AÑO
// =========================================================

    public int contarPagosPorAnio(int anio) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(COUNT_BY_ANIO))
        {

            ps.setInt(1, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }

    // =========================================================
// SUMAR PAGOS DE TODO EL SISTEMA POR AÑO
// =========================================================
    public double sumarPagosPorAnio(int anio) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SUM_BY_ANIO))
        {

            ps.setInt(1, anio);

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getDouble("total");
                }
            }
        }

        return 0.0;
    }

}
