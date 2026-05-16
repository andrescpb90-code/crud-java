package util;

import java.sql.Connection;

/*
 * Clase de prueba para verificar que la conexión a la BD funciona correctamente
 */
public class TestConexion {

    public static void main(String[] args) {

        // Intentar obtener conexión
        Connection conn = Conexion.getConnection();

        // Validar resultado
        if (conn != null) {
            System.out.println("🔥 Conexión establecida correctamente");
        } else {
            System.out.println("❌ No se pudo conectar a la base de datos");
        }
    }
}
