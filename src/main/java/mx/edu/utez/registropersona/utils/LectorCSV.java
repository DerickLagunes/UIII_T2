package mx.edu.utez.registropersona.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LectorCSV {

    public static List<String[]> leerArchivoCSV(String rutaArchivo) {
        List<String[]> todasLasLineas = new ArrayList<>();
        // Usamos try-with-resources para asegurar que el archivo se cierre automáticamente
        try (CSVReader reader = new CSVReader(new FileReader(rutaArchivo, StandardCharsets.UTF_8))) {

            // Lee todas las líneas de golpe
            todasLasLineas = reader.readAll();

            // Recorremos las líneas e imprimimos el contenido
            for (String[] fila : todasLasLineas) {
                for (String columna : fila) {
                    System.out.print(columna + " | ");
                }
                System.out.println(); // Salto de línea para la siguiente fila
            }

            return todasLasLineas;

        } catch (IOException e) {
            System.err.println("Error al leer el archivo en la ruta especificada: " + e.getMessage());
        } catch (CsvException e) {
            System.err.println("Error en el formato del CSV: " + e.getMessage());
        }
        return todasLasLineas;
    }

    public static void main(String[] args) {
        // Reemplaza esto con la ruta real de tu archivo
        String ruta = "C:\\Users\\Derick\\Desktop\\PracticasJava\\Nuevacarpeta\\RegistroPersona\\target\\RegistroPersona-1.0-SNAPSHOT\\BD_personas.csv";
        leerArchivoCSV(ruta);
    }
}
