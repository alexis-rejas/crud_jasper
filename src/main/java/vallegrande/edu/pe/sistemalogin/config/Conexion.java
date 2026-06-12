package vallegrande.edu.pe.sistemalogin.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de configuración de conexión a MySQL.
 * La base de datos corre en Docker (docker-compose.yml).
 *
 * Para levantar el contenedor:
 *   docker-compose up -d
 */
public class Conexion {

    private static final String URL      = "jdbc:mysql://localhost:3306/sistemalogin?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Lima";
    private static final String USER     = "root";
    private static final String PASSWORD = "root";

    /**
     * Retorna una conexión activa a la base de datos.
     * El llamador es responsable de cerrarla (try-with-resources recomendado).
     */
    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo conectar a la base de datos: " + e.getMessage(), e);
        }
    }
}
