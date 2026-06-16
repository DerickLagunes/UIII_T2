<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Formulario de registro</title>
</head>
<body>
    <main>
        <form action="persona" method="post">
            <label for="nombre">nombre:</label>
            <input type="text" name="nombre" id="nombre" required>
            <br>
            <label for="edad">edad:</label>
            <input type="number" name="edad" id="edad" required>
            <br>
            <button type="submit">Registrar persona</button>
        </form>
    </main>
</body>
</html>