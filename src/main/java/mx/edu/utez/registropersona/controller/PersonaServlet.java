package mx.edu.utez.registropersona.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mx.edu.utez.registropersona.model.Persona;
import mx.edu.utez.registropersona.model.PersonaDao;
import mx.edu.utez.registropersona.utils.RegistroPersona;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "PersonaServlet", value = "/persona")
public class PersonaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Datos que mandaron del form
        String nombre = req.getParameter("nombre");
        String apellidos = req.getParameter("apellidos");
        String matricula = req.getParameter("matricula");
        String foto = req.getParameter("foto");
        int edad = Integer.parseInt(req.getParameter("edad"));
        //Procesamiento de los datos
        String esMayorDeEdad = edad >= 18 ? "si":"no";

        //Registrar la respuesta en el texto
        String rutaProyecto = req.getServletContext().getRealPath("/");
        //nombre,apellidos,edad,matricula,foto,es_mayor
        RegistroPersona.escribirNuevaLinea(
                rutaProyecto+"/BD_personas.csv",
                nombre+","+apellidos+","+edad+","+matricula+","+foto+","+esMayorDeEdad);
        System.out.println("persona registrada exitosamente en BD");

        //Regreso al usuario a la pagina
        resp.sendRedirect("persona");

    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PersonaDao dao = new PersonaDao();
        List<Persona> personas = dao.readPersonas(req.getServletContext().getRealPath("/")+"/BD_personas.csv");
        req.getSession().setAttribute("personas", personas);
        resp.sendRedirect("index.jsp");
    }
}
