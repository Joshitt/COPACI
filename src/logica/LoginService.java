package logica;

import dao.UsuarioDAO;
import modelos.Usuario;
import seguridad.PasswordHasher;
import seguridad.SessionManager;

public class LoginService
{

    private final UsuarioDAO usuarioDAO;

    public LoginService()
    {
        this.usuarioDAO = new UsuarioDAO();
    }

    // ============================================================
    //   LOGIN (validación completa)
    // ============================================================
    public Usuario login(String username, String password) throws Exception
    {

        if (username == null || username.isBlank())
        {
            throw new Exception("El nombre de usuario no puede estar vacío.");
        }

        if (password == null || password.isBlank())
        {
            throw new Exception("La contraseña no puede estar vacía.");
        }

        // 1. Buscar usuario
        Usuario usuario = usuarioDAO.buscarPorUsername(username);

        if (usuario == null)
        {
            throw new Exception("Usuario no encontrado.");
        }

        // 2. Validar estado activo
        if (!usuario.isActivo())
        {
            throw new Exception("La cuenta está desactivada. Contacte al administrador.");
        }

        // 3. Validar contraseña utilizando BCrypt
        boolean passwordCorrecta = PasswordHasher.verify(password, usuario.getPasswordHash());

        if (!passwordCorrecta)
        {
            throw new Exception("Contraseña incorrecta.");
        }

        // 4. Guardar sesión
        SessionManager.iniciarSesion(usuario);

        return usuario;
    }

    // ============================================================
    //   Cerrar sesión
    // ============================================================
    public void logout()
    {
        SessionManager.cerrarSesion();
    }

    // ============================================================
    //   Saber si hay una sesión activa
    // ============================================================
    public boolean haySesionActiva()
    {
        return SessionManager.getUsuarioActual() != null;
    }

    // ============================================================
    //   Obtener el usuario actual
    // ============================================================
    public Usuario getUsuarioActual()
    {
        return SessionManager.getUsuarioActual();
    }
}
