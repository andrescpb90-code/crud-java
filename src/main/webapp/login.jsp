<%@ page contentType="text/html;charset=UTF-8" %>

<!--
    Página de login del sistema
    Permite ingresar usuario y contraseña
    Envía los datos al LoginServlet
-->

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/global.css">
	<link rel="stylesheet" href="css/login.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>

<h2>Iniciar Sesión</h2>

<!-- 
    Formulario que envía datos al servlet
    method="post" → envío seguro
-->
<form action="LoginServlet" method="post">

    <!-- Campo usuario -->
    <label>Usuario:</label><br>
    <input type="text" name="username" required><br><br>

    <!-- Campo contraseña -->
    <label>Contraseña:</label><br>
    <input type="password" name="password" required><br><br>

    <!-- Botón enviar -->
    <button type="submit">Ingresar</button>

</form>

</body>
</html>