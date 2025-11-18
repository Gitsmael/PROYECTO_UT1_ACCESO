package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import modelo.Ciudad;

public class LeerConfig {

    // Método que devuelve todas las ciudades cargadas desde los JSON
    public static List<Ciudad> cargarDatosCiudades() {
        Properties configuracion = new Properties();
        List<Ciudad> listaCiudades = new ArrayList<>();

        try {
            configuracion.load(new FileReader("src/resources/config.properties"));

            Set<String> ciudades = configuracion.stringPropertyNames();

            for (String ciudadClave : ciudades) {
                String url = configuracion.getProperty(ciudadClave);
                String rutaArchivo = "src/resources/" + ciudadClave + ".json";

                try {
                    descargarYFormatearJSON(url, rutaArchivo);
                    Ciudad ciudad = leerDatosJSON(rutaArchivo);
                    if (ciudad != null) listaCiudades.add(ciudad);

                } catch (IOException e) {
                    System.out.println("Error procesando " + ciudadClave + ": " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo config.properties: " + e.getMessage());
        }

        return listaCiudades;
    }

    private static void descargarYFormatearJSON(String urlStr, String rutaArchivo) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(new URL(urlStr));
        mapper.writerWithDefaultPrettyPrinter().writeValue(new java.io.File(rutaArchivo), json);
    }

    public static Ciudad leerDatosJSON(String rutaArchivo) {
        ObjectMapper mapper = new ObjectMapper();
        Ciudad ciudadObjeto = null;

        try {
            JsonNode root = mapper.readTree(new java.io.File(rutaArchivo));
            JsonNode city = root.get("city");

            if (city != null) {
                String nombreCiudad = city.get("cityName").asText();
                ciudadObjeto = new Ciudad(nombreCiudad);

                JsonNode pronosticos = city.get("forecast").get("forecastDay");

                for (JsonNode dia : pronosticos) {
                    String fecha = dia.get("forecastDate").asText();
                    String minTemp = dia.get("minTemp").asText();
                    String maxTemp = dia.get("maxTemp").asText();
                    int codigoIcono = dia.has("weatherIcon") ? dia.get("weatherIcon").asInt() : -1;

                    ciudadObjeto.addPronostico(new Ciudad.Pronostico(fecha, maxTemp, minTemp, codigoIcono));
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo JSON: " + rutaArchivo + " → " + e.getMessage());
        }

        return ciudadObjeto;
    }
}
