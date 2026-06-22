package mx.edu.utez.registropersona.model;

import mx.edu.utez.registropersona.utils.LectorCSV;
import mx.edu.utez.registropersona.utils.RegistroPersona;

import java.util.ArrayList;
import java.util.List;

import static mx.edu.utez.registropersona.utils.LectorCSV.leerArchivoCSV;

//Data Access Object
public class PersonaDao {

    //ir a la BD a obtener, leer, actualizar y borrar la información
    public boolean createPersona(Persona p, String ruta){
        RegistroPersona.escribirNuevaLinea(
                ruta,
                p.getNombre()+","+p.getApellidos()+","+p.getEdad()+","
                        +p.getMatricula()+","+p.getFoto()+","+p.getEsMayor()
        );
        return true;
    }

    public List<Persona> readPersonas(String ruta){
        List<Persona> personas = new ArrayList<>();
        List<String[]> lineas = LectorCSV.leerArchivoCSV(ruta);
        lineas.removeFirst();
        for (String[] fila : lineas) {
            Persona p = new Persona();
            p.setNombre(fila[0]);
            p.setApellidos(fila[1]);
            p.setEdad(Integer.parseInt(fila[2]));
            p.setMatricula(fila[3]);
            p.setFoto(fila[4]);
            p.setEsMayor(fila[5]);
            personas.add(p);
        }
        return personas;
    }

}
