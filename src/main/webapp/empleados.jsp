<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Empleado" %>

<%
    // Validar sesión
    HttpSession sessionActual = request.getSession(false);
    if (sessionActual == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Empleados</title>
    <link rel="stylesheet" href="css/global.css">
	<link rel="stylesheet" href="css/empleados.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<%
    /*
     * Datos del empleado a editar
     */
    ResultSet edit = (ResultSet) request.getAttribute("empleadoEdit");
%>
<body>

<h2>Gestión de Empleados</h2>

<!-- FORMULARIO -->
<form action="EmpleadoServlet" method="post">
    <!-- ID oculto para saber si es UPDATE -->
	<input type="hidden" name="id" 
	value="<%= (edit != null) ? edit.getInt("id_empleado") : "" %>">
    
    <input name="nombre" 
	value="<%= (edit != null) ? edit.getString("nombre") : "" %>">
    <input name="email" 
	value="<%= (edit != null) ? edit.getString("email") : "" %>">
    <input name="rol" 
	value="<%= (edit != null) ? edit.getString("rol") : "" %>">
    <select name="departamento">
    <option value="1">Ventas</option>
    <option value="2">RRHH</option>
    <option value="3">IT</option>
	</select>
    <button type="submit">Guardar</button>
</form>

<hr>

<!-- TABLA -->
<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Email</th>
        <th>Rol</th>
        <th>Departamento</th>
        <th>Acciones</th>
    </tr>

<%
    List<Empleado> lista = (List<Empleado>) request.getAttribute("empleados");

    if (lista != null) {
        for (Empleado e : lista) {
%>

    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getNombre() %></td>
        <td><%= e.getEmail() %></td>
        <td><%= e.getRol() %></td>
        <td><%= e.getDepartamento() %></td>
        
        <td>
        
        <!-- 
        Botón editar
        Envía acción al servlet con el ID del empleado
    	-->
        <a href="EmpleadoServlet?action=editar&id=<%= e.getId() %>">
    		Editar
		</a>
        
        
   		<!-- 
        Botón eliminar
        Envía acción al servlet con el ID del empleado
    	-->
    		<a href="EmpleadoServlet?action=eliminar&id=<%= e.getId() %>">
        	Eliminar
    		</a>
		</td>
        
        
        
    </tr>
<%
        }
    }
%>

</table>

</body>
</html>