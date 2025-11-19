package logica;

import dao.UsuarioDAO;
import modelos.Usuario;
import seguridad.PasswordHasher;

import java.sql.SQLException;
import java.util.List;

public class UsuarioService
{

    private final UsuarioDAO usuarioDAO;

    public UsuarioService()
    {
        this.usuarioDAO = new UsuarioDAO();
    }

    // ============================================================
    //   Crear usuario con validaciones
    // ============================================================
    public boolean crearUsuario(String username,
            String passwordPlano,
            int idRol,
            Integer idCiudadano) throws Exception
    {

        // 1. Validar username duplicado
        if (usuarioDAO.buscarPorUsername(username) != null)
        {
            throw new Exception("El nombre de usuario ya existe.");
        }

        // 2. Validación mínima de contraseña
        if (passwordPlano.length() < 6)
        {
            throw new Exception("La contraseña debe tener al menos 6 caracteres.");
        }

        // 3. Crear objeto Usuario
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setIdRol(idRol);
        u.setIdCiudadano(idCiudadano);
        u.setActivo(true);

        // 4. Guardar (DAO hashea la contraseña)
        return usuarioDAO.crearUsuario(u, passwordPlano);
    }

    // ============================================================
    //   Buscar usuario por username
    // ============================================================
    public Usuario buscarPorUsername(String username) throws SQLException
    {
        return usuarioDAO.buscarPorUsername(username);
    }

    // ============================================================
    //   Buscar por ID
    // ============================================================
    public Usuario buscarPorId(int idUsuario) throws SQLException
    {
        return usuarioDAO.buscarPorId(idUsuario);
    }

    // ============================================================
    //   Listar usuarios
    // ============================================================
    public List<Usuario> listarUsuarios() throws SQLException
    {
        return usuarioDAO.listar();
    }

    // ============================================================
    //   Cambiar contraseña
    // ============================================================
    public boolean cambiarPassword(int idUsuario, String nuevaPassword) throws Exception
    {

        if (nuevaPassword.length() < 6)
        {
            throw new Exception("La contraseña debe tener al menos 6 caracteres.");
        }

        return usuarioDAO.cambiarPassword(idUsuario, nuevaPassword);
    }

    // ============================================================
    //   Activar o desactivar usuario
    // ============================================================
    public boolean cambiarEstado(int idUsuario, boolean activo) throws SQLException
    {
        return usuarioDAO.cambiarEstado(idUsuario, activo);
    }

    // ============================================================
    //   Eliminar usuario
    // ============================================================
    public boolean eliminarUsuario(int idUsuario) throws SQLException
    {
        return usuarioDAO.eliminar(idUsuario);
    }

    // ============================================================
    //   Validar credenciales (si no quieres usar LoginService)
    // ============================================================
    public Usuario validarLogin(String username, String password) throws Exception
    {

        Usuario u = usuarioDAO.buscarPorUsername(username);

        if (u == null)
        {
            throw new Exception("Usuario no encontrado.");
        }

        if (!u.isActivo())
        {
            throw new Exception("La cuenta está desactivada.");
        }

        if (!PasswordHasher.verify(password, u.getPasswordHash()))
        {
            throw new Exception("Contraseña incorrecta.");
        }

        return u;
    }
}
