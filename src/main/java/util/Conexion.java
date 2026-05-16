package util;

import java.sql.Connection;
import java.sql.DriverManager;

/*
 * Clase de utilidad para gestionar la conexión con PostgreSQL.
 * 
 * RESPONSABILIDAD:
 * - Establecer la conexión con la base de datos
 * - No contiene lógica de negocio (login, CRUD, etc.)
 * 
 * IMPORTANTE:
 * - USER y PASSWORD corresponden al acceso a PostgreSQL
 * - NO son usuarios del sistema (login)
 */
public class Conexion {

    // URL de conexión a la base de datos SGDD
    private static final String URL = "jdbc:postgresql://localhost:5432/SGDD";

    // Usuario de PostgreSQL
    private static final String USER = "postgres";

    // Contraseña de PostgreSQL
    private static final String PASSWORD = "Ypqh0939?";

    /*
     * Método que retorna una conexión activa a la base de datos
     */
    public static Connection getConnection() {

        Connection conn = null;

        try {
            // 1. Cargar el driver JDBC de PostgreSQL
            Class.forName("org.postgresql.Driver");

            // 2. Establecer la conexión
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Conexión exitosa a la base de datos SGDD");

        } catch (Exception e) {

            System.out.println("❌ Error al conectar con PostgreSQL");
            e.printStackTrace();
        }

        return conn;
    }
}