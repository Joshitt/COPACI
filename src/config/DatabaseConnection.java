package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection
{

    private static final String URL = "jdbc:mysql://localhost:3306/copaci_sistem?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "123456";

    private static final ThreadLocal<Connection> hiloConexion = ThreadLocal.withInitial(() ->
    {
        try
        {
            System.out.println("Iniciando conexión de hilo...");
            Connection c = DriverManager.getConnection(URL, USER, PASS);
            c.setAutoCommit(true);
            return c;
        } catch (Exception e)
        {
            throw new RuntimeException("Error creando conexión de hilo: " + e.getMessage());
        }
    });

    public static Connection getConnection()
    {
        return hiloConexion.get();
    }

    // IMPORTANTE:
    // No cerrar la conexión aquí. Solo si finaliza el sistema.
    public static void closeConnection()
    {
        try
        {
            Connection c = hiloConexion.get();
            if (c != null && !c.isClosed())
            {
                c.close();
                hiloConexion.remove();
            }
        } catch (Exception ignored)
        {
        }
    }
}
