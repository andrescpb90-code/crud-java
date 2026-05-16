package servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/*
 * Servlet encargado de cerrar sesión del usuario
 */
@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        /*
         * Obtener la sesión actual y destruirla
         */
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate(); // elimina la sesión
        }

        // Redirigir al login
        response.sendRedirect("login.jsp");
    }
}
