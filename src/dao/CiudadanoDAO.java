package dao;

import config.DatabaseConnection;
import modelos.Ciudadano;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CiudadanoDAO
{

    private static final String INSERT_SQL
            = "INSERT INTO ciudadano (nombre, apellidos, fecha_nacimiento, lugar_nacimiento, domicilio, telefono, "
            + "estado_civil, ocupacion, grado_estudios, originario_almaya, certificado_numero, tipo, categoria, fecha_alta) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_DATE)";

    private static final String UPDATE_SQL
            = "UPDATE ciudadano SET nombre=?, apellidos=?, fecha_nacimiento=?, lugar_nacimiento=?, domicilio=?, telefono=?, "
            + "estado_civil=?, ocupacion=?, grado_estudios=?, originario_almaya=?, certificado_numero=?, tipo=?, categoria=? "
            + "WHERE id_ciudadano=?";

    private static final String SELECT_BY_ID
            = "SELECT * FROM ciudadano WHERE id_ciudadano=?";

    private static final String SELECT_BY_CURP
            = "SELECT * FROM ciudadano WHERE certificado_numero=?";

    private static final String SELECT_ALL
            = "SELECT * FROM ciudadano";

    private static final String BUSCAR_NOMBRE
            = "SELECT * FROM ciudadano WHERE nombre LIKE ? OR apellidos LIKE ?";

    private static final String MARCAR_FALLECIDO
            = "UPDATE ciudadano SET fallecido=1, fecha_fallecimiento=CURRENT_DATE WHERE id_ciudadano=?";

    // --------------------------------------------------------------------
    // INSERTAR CIUDADANO
    // --------------------------------------------------------------------
    public void insertar(Ciudadano c) throws SQLException
    {

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(INSERT_SQL);

        ps.setString(1, c.getNombre());
        ps.setString(2, c.getApellidos());
        ps.setDate(3, c.getFechaNacimiento());
        ps.setString(4, c.getLugarNacimiento());
        ps.setString(5, c.getDomicilio());
        ps.setString(6, c.getTelefono());
        ps.setString(7, c.getEstadoCivil());
        ps.setString(8, c.getOcupacion());
        ps.setString(9, c.getGradoEstudios());
        ps.setBoolean(10, c.isOriginarioAlmaya());
        ps.setString(11, c.getCertificadoNumero());
        ps.setString(12, c.getTipo());
        ps.setString(13, c.getCategoria());

        ps.executeUpdate();
        ps.close();
    }

    // --------------------------------------------------------------------
    // ACTUALIZAR
    // --------------------------------------------------------------------
    public void actualizar(Ciudadano c) throws SQLException
    {

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(UPDATE_SQL);

        ps.setString(1, c.getNombre());
        ps.setString(2, c.getApellidos());
        ps.setDate(3, c.getFechaNacimiento());
        ps.setString(4, c.getLugarNacimiento());
        ps.setString(5, c.getDomicilio());
        ps.setString(6, c.getTelefono());
        ps.setString(7, c.getEstadoCivil());
        ps.setString(8, c.getOcupacion());
        ps.setString(9, c.getGradoEstudios());
        ps.setBoolean(10, c.isOriginarioAlmaya());
        ps.setString(11, c.getCertificadoNumero());
        ps.setString(12, c.getTipo());
        ps.setString(13, c.getCategoria());
        ps.setInt(14, c.getIdCiudadano());

        ps.executeUpdate();
        ps.close();
    }

    // --------------------------------------------------------------------
    // BUSCAR POR ID
    // --------------------------------------------------------------------
    public Ciudadano buscarPorId(int id) throws SQLException
    {

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Ciudadano c = null;

        if (rs.next())
        {
            c = mapCiudadano(rs);
        }

        rs.close();
        ps.close();
        return c;
    }

    // --------------------------------------------------------------------
    // BUSCAR POR CERTIFICADO (CURP COMUNAL)
    // --------------------------------------------------------------------
    public Ciudadano buscarPorCertificado(String certificado) throws SQLException
    {

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(SELECT_BY_CURP);

        ps.setString(1, certificado);
        ResultSet rs = ps.executeQuery();

        Ciudadano c = null;
        if (rs.next())
        {
            c = mapCiudadano(rs);
        }

        rs.close();
        ps.close();
        return c;
    }

    // --------------------------------------------------------------------
    // LISTAR TODOS
    // --------------------------------------------------------------------
    public List<Ciudadano> listarTodos() throws SQLException
    {

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
        ResultSet rs = ps.executeQuery();

        List<Ciudadano> lista = new ArrayList<>();
        while (rs.next())
        {
            lista.add(mapCiudadano(rs));
        }

        rs.close();
        ps.close();
        return lista;
    }

    // --------------------------------------------------------------------
    // BUSCAR POR NOMBRE/APELLIDO
    // --------------------------------------------------------------------
    public List<Ciudadano> buscarNombre(String texto) throws SQLException
    {

        String like = "%" + texto + "%";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(BUSCAR_NOMBRE);

        ps.setString(1, like);
        ps.setString(2, like);

        ResultSet rs = ps.executeQuery();

        List<Ciudadano> lista = new ArrayList<>();
        while (rs.next())
        {
            lista.add(mapCiudadano(rs));
        }

        rs.close();
        ps.close();
        return lista;
    }

    // --------------------------------------------------------------------
    // MARCAR FALLECIDO
    // --------------------------------------------------------------------
    public void marcarFallecido(int id) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(MARCAR_FALLECIDO))
        {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // --------------------------------------------------------------------
    // MÉTODO INTERNO PARA VERTER BD → OBJETO
    // --------------------------------------------------------------------
    private Ciudadano mapCiudadano(ResultSet rs) throws SQLException
    {

        Ciudadano c = new Ciudadano();

        c.setIdCiudadano(rs.getInt("id_ciudadano"));
        c.setNombre(rs.getString("nombre"));
        c.setApellidos(rs.getString("apellidos"));
        c.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
        c.setLugarNacimiento(rs.getString("lugar_nacimiento"));
        c.setDomicilio(rs.getString("domicilio"));
        c.setTelefono(rs.getString("telefono"));
        c.setEstadoCivil(rs.getString("estado_civil"));
        c.setOcupacion(rs.getString("ocupacion"));
        c.setGradoEstudios(rs.getString("grado_estudios"));
        c.setOriginarioAlmaya(rs.getBoolean("originario_almaya"));
        c.setCertificadoNumero(rs.getString("certificado_numero"));
        c.setTipo(rs.getString("tipo"));
        c.setCategoria(rs.getString("categoria"));
        c.setFechaAlta(rs.getDate("fecha_alta"));
        c.setFallecido(rs.getBoolean("fallecido"));
        c.setFechaFallecimiento(rs.getDate("fecha_fallecimiento"));

        return c;
    }

    public List<Ciudadano> listar() throws SQLException
    {
        return listarTodos();
    }
    // --------------------------------------------------------------
// ELIMINAR (Físico) — Borra completamente al ciudadano
// --------------------------------------------------------------
    private static final String DELETE_SQL
            = "DELETE FROM ciudadano WHERE id_ciudadano=?";

    public void eliminar(int idCiudadano) throws SQLException
    {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(DELETE_SQL);

        ps.setInt(1, idCiudadano);
        ps.executeUpdate();

        ps.close();
    }

}
