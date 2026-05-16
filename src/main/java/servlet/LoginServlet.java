package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import util.Conexion;

/*
 * Servlet encargado de procesar el login
 * Recibe datos del formulario y valida contra la BD
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /*
     * Método que maneja el envío del formulario (POST)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ============================
        // 1. CAPTURAR DATOS DEL FORM
        // ============================
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try (Connection conn = Conexion.getConnection()) {

            // ============================
            // 2. CONSULTA SQL
            // ============================
            String sql = "SELECT * FROM inicio_sesion WHERE username = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            // ============================
            // 3. VALIDAR USUARIO
            // ============================
            if (rs.next()) {

                String dbPassword = rs.getString("password_hash");

                // ============================
                // 4. VALIDAR CONTRASEÑA
                // ============================
                if (dbPassword.equals(password)) {

                    // ============================
                    // 5. CREAR SESIÓN
                    // ============================
                    HttpSession session = request.getSession();
                    session.setAttribute("usuario", username);
                    session.setAttribute("rol", rs.getString("rol"));

                    // Redirigir al dashboard
                    response.sendRedirect("dashboard.jsp");

                } else {
                    response.getWriter().println("❌ Contraseña incorrecta");
                }

            } else {
                response.getWriter().println("❌ Usuario no existe");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Error en el servidor");
        }
    }
}