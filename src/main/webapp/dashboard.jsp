<%@ page contentType="text/html;charset=UTF-8" %>

<%
    /*
     * Verificación de sesión
     * Si no existe usuario en sesión → redirigir al login
     */
    HttpSession sessionActual = request.getSession(false);

    if (sessionActual == null || sessionActual.getAttribute("usuario") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="css/global.css">
	<link rel="stylesheet" href="css/dashboard.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>

<h1>Bienvenido al sistema</h1>

<!-- Mostrar usuario logueado -->
<p>Usuario: <%= sessionActual.getAttribute("usuario") %></p>

<a href="empleados.jsp">Ir a empleados</a><br><br>

<!-- Logout -->
<a href="LogoutServlet">Cerrar sesión</a>

</body>
</html>
