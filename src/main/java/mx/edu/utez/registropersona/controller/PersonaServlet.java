package mx.edu.utez.registropersona.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.registropersona.utils.RegistroPersona;

import java.io.IOException;
@WebServlet(name = "PersonaServlet", value = "/persona")
public class PersonaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Datos que mandaron del form
        String nombre = req.getParameter("nombre");
        int edad = Integer.parseInt(req.getParameter("edad"));

        //Procesamiento de los datos
        String mensaje = "Se ha registrado el/la usuario: " + nombre;
        boolean esMayorDeEdad = edad >= 18;
        if(esMayorDeEdad){
            mensaje += " es mayor de edad!";
        }

        //Registrar la respuesta en el texto
        String rutaProyecto = req.getServletContext().getRealPath("/");
        RegistroPersona.escribirNuevaLinea(rutaProyecto+"/BaseDeDatos.txt",mensaje);
        System.out.println("persona registrada exitosamente en BD");

        //Regreso al usuario a la pagina
        resp.sendRedirect("index.jsp");

    }
}
