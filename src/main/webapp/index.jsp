<%@ page import="mx.edu.utez.registropersona.model.Persona" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Formulario de registro</title>
    <link href="assets/css/bootstrap.css" rel="stylesheet">
</head>
<body>
    <main>

        <div class="container">
            <div class="row">
                <div class="col">
                    <form class="form-control" action="persona" method="post">
                        <label class="form-label" for="nombre">nombre:</label>
                        <input class="form-control"  type="text" name="nombre" id="nombre" required>
                        <br>
                        <label class="form-label" for="apellidos">apellidos:</label>
                        <input class="form-control"  type="text" name="apellidos" id="apellidos" required>
                        <br>
                        <label class="form-label" for="edad">edad:</label>
                        <input class="form-control"  type="number" name="edad" id="edad" required>
                        <br>
                        <label class="form-label" for="matricula">matricula:</label>
                        <input class="form-control"  type="text" name="matricula" id="matricula" required>
                        <br>
                        <label class="form-label" for="foto">foto:</label>
                        <input class="form-control"  type="text" name="foto" id="foto" required>
                        <br>
                        <button class="btn btn-primary" type="submit">Registrar persona</button>
                    </form>
                </div>
                <div class="col">
                    <%
                        List<Persona> personas = (List<Persona>) request.getSession().getAttribute("personas");
                        if(personas == null){
                    %>
                    <h3>No hay personas en la BD</h3>
                    <% } else { %>
                    <table>
                        <tr>
                            <th>Nombre</th>
                            <th>Apellido</th>
                            <th>Edad</th>
                            <th>Matricula</th>
                            <th>Foto</th>
                            <th>Es_Mayor</th>
                        </tr>
                        <%
                            for(Persona p: personas){
                        %>
                        <tr>
                            <td><%=p.getNombre()%></td>
                            <td><%=p.getApellidos()%></td>
                            <td><%=p.getEdad()%></td>
                            <td><%=p.getMatricula()%></td>
                            <td><img src="<%=p.getFoto()%>" width="50" /></td>
                            <td><%=p.getEsMayor()%></td>
                        </tr>
                        <% } %>
                    </table>
                    <%}%>
                </div>
            </div>
        </div>

    </main>

<script src="assets/js/bootstrap.js"></script>
</body>
</html>