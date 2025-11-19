package seguridad;

import modelos.Usuario;

import java.time.LocalDateTime;

public class SessionManager {

    private static Usuario usuarioActual = null;
    private static LocalDateTime inicioSesion = null;

    // Para evitar condiciones de carrera
    private static final Object LOCK = new Object();

    // Tiempo máximo de sesión (minutos)
    private static final int SESSION_TIMEOUT_MINUTOS = 120;

    // ======================================================================
    // INICIAR SESIÓN
    // ======================================================================
    public static void iniciarSesion(Usuario u) {
        synchronized (LOCK) {
            usuarioActual = u;
            inicioSesion = LocalDateTime.now();
        }
    }

    // ======================================================================
    // CERRAR SESIÓN
    // ======================================================================
    public static void cerrarSesion() {
        synchronized (LOCK) {
            usuarioActual = null;
            inicioSesion = null;
        }
    }

    // ======================================================================
    // OBTENER USUARIO ACTUAL
    // ======================================================================
    public static Usuario getUsuarioActual() {
        synchronized (LOCK) {
            return usuarioActual;
        }
    }

    // ======================================================================
    // ¿HAY SESIÓN ACTIVA?
    // ======================================================================
    public static boolean haySesionActiva() {
        synchronized (LOCK) {
            return usuarioActual != null && !sesionExpirada();
        }
    }

    // ======================================================================
    // VALIDAR SI LA SESIÓN EXPIRÓ
    // ======================================================================
    public static boolean sesionExpirada() {
        if (inicioSesion == null) return true;

        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime expira = inicioSesion.plusMinutes(SESSION_TIMEOUT_MINUTOS);

        return ahora.isAfter(expira);
    }

    // ======================================================================
    // REFRESCAR SESIÓN (opcional, si hay actividad)
    // ======================================================================
    public static void refrescarSesion() {
        synchronized (LOCK) {
            inicioSesion = LocalDateTime.now();
        }
    }

    // ======================================================================
    // OBTENER ROL DEL USUARIO
    // ======================================================================
    public static String getRol() {
        synchronized (LOCK) {
            return (usuarioActual != null) ? usuarioActual.getRolNombre() : null;
        }
    }

    // ======================================================================
    // VALIDAR PERMISOS POR ROL
    // ======================================================================
    public static boolean tienePermiso(String permiso) {

        if (usuarioActual == null) return false;

        String rol = usuarioActual.getRolNombre();

        switch (rol) {

            case "superadmin":
                return true; // acceso total

            case "presidente":
                return permiso.equals("VER") ||
                       permiso.equals("EDITAR") ||
                       permiso.equals("PAGOS");

            case "secretario":
                return permiso.equals("VER") ||
                       permiso.equals("EDITAR");

            case "tesorero":
                return permiso.equals("VER") ||
                       permiso.equals("PAGOS");

            case "vocal":
                return permiso.equals("VER");

            default:
                return false;
        }
    }
}
