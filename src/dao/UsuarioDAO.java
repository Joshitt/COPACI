package dao;

import config.DatabaseConnection;
import modelos.Usuario;
import seguridad.PasswordHasher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO
{

    // ============================================================
    // SQL BASE
    // ============================================================
    private static final String INSERT_SQL
            = "INSERT INTO usuario (id_ciudadano, username, password_hash, id_rol, activo) "
            + "VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_BY_USERNAME
            = "SELECT u.*, r.nombre AS rol_nombre "
            + "FROM usuario u "
            + "JOIN rol r ON u.id_rol = r.id_rol "
            + "WHERE u.username = ? LIMIT 1";

    private static final String SELECT_BY_ID
            = "SELECT u.*, r.nombre AS rol_nombre "
            + "FROM usuario u "
            + "JOIN rol r ON u.id_rol = r.id_rol "
            + "WHERE u.id_usuario = ?";

    private static final String SELECT_ALL
            = "SELECT u.*, r.nombre AS rol_nombre "
            + "FROM usuario u "
            + "JOIN rol r ON u.id_rol = r.id_rol";

    private static final String UPDATE_SQL
            = "UPDATE usuario SET id_ciudadano=?, username=?, id_rol=?, activo=? "
            + "WHERE id_usuario=?";

    private static final String UPDATE_PASSWORD
            = "UPDATE usuario SET password_hash=? WHERE id_usuario=?";

    private static final String UPDATE_ESTADO
            = "UPDATE usuario SET activo=? WHERE id_usuario=?";

    private static final String DELETE_SQL
            = "DELETE FROM usuario WHERE id_usuario=?";

    // ============================================================
    // CREAR USUARIO (Hashea contraseña automáticamente)
    // ============================================================
    public boolean crearUsuario(Usuario usuario, String passwordPlano) throws SQLException
    {

        String hash = PasswordHasher.hash(passwordPlano);

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS))
        {

            if (usuario.getIdCiudadano() != null)
            {
                ps.setInt(1, usuario.getIdCiudadano());
            } else
            {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setString(2, usuario.getUsername());
            ps.setString(3, hash);
            ps.setInt(4, usuario.getIdRol());
            ps.setBoolean(5, usuario.isActivo());

            int filas = ps.executeUpdate();

            if (filas > 0)
            {
                try (ResultSet rs = ps.getGeneratedKeys())
                {
                    if (rs.next())
                    {
                        usuario.setIdUsuario(rs.getInt(1));
                    }
                }
                return true;
            }
        }
        return false;
    }

    // ============================================================
    // BUSCAR POR USERNAME
    // ============================================================
    public Usuario buscarPorUsername(String username) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_USERNAME))
        {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery())
            {

                if (rs.next())
                {
                    return mapUsuario(rs);
                }
            }
        }
        return null;
    }

    // ============================================================
    // BUSCAR POR ID
    // ============================================================
    public Usuario buscarPorId(int idUsuario) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID))
        {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery())
            {

                if (rs.next())
                {
                    return mapUsuario(rs);
                }
            }
        }
        return null;
    }

    // ============================================================
    // LISTAR TODOS LOS USUARIOS
    // ============================================================
    public List<Usuario> listar() throws SQLException
    {

        List<Usuario> lista = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(SELECT_ALL); ResultSet rs = ps.executeQuery())
        {

            while (rs.next())
            {
                lista.add(mapUsuario(rs));
            }
        }
        return lista;
    }

    // ============================================================
    // ACTUALIZAR USUARIO (sin contraseña)
    // ============================================================
    public boolean actualizar(Usuario u) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_SQL))
        {

            if (u.getIdCiudadano() != null)
            {
                ps.setInt(1, u.getIdCiudadano());
            } else
            {
                ps.setNull(1, Types.INTEGER);
            }

            ps.setString(2, u.getUsername());
            ps.setInt(3, u.getIdRol());
            ps.setBoolean(4, u.isActivo());
            ps.setInt(5, u.getIdUsuario());

            return ps.executeUpdate() > 0;
        }
    }

    // ============================================================
    // CAMBIAR CONTRASEÑA
    // ============================================================
    public boolean cambiarPassword(int idUsuario, String nuevaPassword) throws SQLException
    {

        String hash = PasswordHasher.hash(nuevaPassword);

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_PASSWORD))
        {

            ps.setString(1, hash);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    // ============================================================
    // ACTIVAR/DESACTIVAR USUARIO
    // ============================================================
    public boolean cambiarEstado(int idUsuario, boolean activo) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(UPDATE_ESTADO))
        {

            ps.setBoolean(1, activo);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    public boolean eliminar(int idUsuario) throws SQLException
    {

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(DELETE_SQL))
        {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    // ============================================================
    // MAPEO BD → OBJETO USUARIO
    // ============================================================
    private Usuario mapUsuario(ResultSet rs) throws SQLException
    {

        Usuario u = new Usuario();

        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setIdCiudadano((Integer) rs.getObject("id_ciudadano"));
        u.setUsername(rs.getString("username"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setIdRol(rs.getInt("id_rol"));
        u.setActivo(rs.getBoolean("activo"));
        u.setRolNombre(rs.getString("rol_nombre")); // <- IMPORTANTE

        return u;
    }
}
