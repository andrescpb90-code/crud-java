package servlet;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.Empleado;
import util.Conexion;

/*
 * Servlet encargado del CRUD de empleados
 */
@WebServlet("/EmpleadoServlet")
public class EmpleadoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /*
     * GET → LISTAR empleados
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        List<Empleado> lista = new ArrayList<>();

        /*
         * Captura la acción enviada desde la URL
         * Ejemplo:
         * EmpleadoServlet?action=eliminar&id=1
         */
        String action = request.getParameter("action");
        
        
        try (Connection conn = Conexion.getConnection()) {

        	
        	// ============================================
            // ELIMINAR (DELETE)
            // ============================================
            /*
             * Si la acción es "eliminar"
             * elimina el empleado de la base de datos
             */
        	if ("eliminar".equals(action)) {

        	    int id = Integer.parseInt(request.getParameter("id"));

        	    String sql = "DELETE FROM empleados WHERE id_empleado=?";

        	    PreparedStatement ps = conn.prepareStatement(sql);
        	    ps.setInt(1, id);

        	    ps.executeUpdate();
        	}
            
         // ============================================
            // EDITAR (CARGAR DATOS)
            // ============================================
            if ("editar".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                String sql = "SELECT * FROM empleados WHERE id_empleado=?";

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    request.setAttribute("empleadoEdit", rs);
                }
            }


            // ============================================
            // LISTAR EMPLEADOS
            // ============================================
            
            String sql = "SELECT * FROM empleados";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<Empleado> lista = new ArrayList<>();

            while (rs.next()) {
                Empleado e = new Empleado();

                e.setId(rs.getInt("id_empleado"));
                e.setNombre(rs.getString("nombre"));
                e.setEmail(rs.getString("email"));
                e.setRol(rs.getString("rol"));
                e.setDepartamento(rs.getInt("departamento"));

                lista.add(e);
            }

            request.setAttribute("empleados", lista);
            request.getRequestDispatcher("empleados.jsp").forward(request, response);
    /*
     * POST → CREAR empleado
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

    	 /*
         * Captura datos del formulario
         */
    	String idParam = request.getParameter("id");
    	String nombre = request.getParameter("nombre");
    	String email = request.getParameter("email");
    	String rol = request.getParameter("rol");
    	int departamento = Integer.parseInt(request.getParameter("departamento"));

        /*
         * Captura el ID (si existe → edición)
         */
        String idParam = request.getParameter("id");

        try (Connection conn = Conexion.getConnection()) {

        	if (idParam != null && !idParam.isEmpty()) { 

        		/*
                 * ============================
                 * UPDATE
                 * ============================
                 */
        		
        	    int id = Integer.parseInt(idParam);

        	    String sql = "UPDATE empleados SET nombre=?, email=?, departamento=?, rol=? WHERE id_empleado=?";

        	    PreparedStatement ps = conn.prepareStatement(sql);

        	    ps.setString(1, nombre);
        	    ps.setString(2, email);
        	    ps.setInt(3, departamento);
        	    ps.setString(4, rol);
        	    ps.setInt(5, id);

        	    ps.executeUpdate();
        	} else {

        		/*
                 * ============================
                 * INSERT (CREAR)
                 * ============================
                 */
        		
        	    String sql = "INSERT INTO empleados (nombre, email, departamento, rol) VALUES (?, ?, ?, ?)";

        	    PreparedStatement ps = conn.prepareStatement(sql);

        	    ps.setString(1, nombre);
        	    ps.setString(2, email);
        	    ps.setInt(3, departamento);
        	    ps.setString(4, rol);

        	    ps.executeUpdate();
        	}

            /*
             * Redirige para recargar la tabla
             */
        	response.sendRedirect("EmpleadoServlet");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}