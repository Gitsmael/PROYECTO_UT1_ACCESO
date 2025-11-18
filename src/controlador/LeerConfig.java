package controlador;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Properties;
import java.util.Set;
import modelo.Ciudad;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

public class LeerConfig {

    public static void main(String[] args) {
        Properties configuracion = new Properties();
        try {
        	
        	
            // Cargar el archivo de configuración
            configuracion.load(new FileReader("src/resources/config.properties"));

            // Obtener todas las claves (ciudades)
            Set<String> ciudades = configuracion.stringPropertyNames();

            System.out.println("=== DESCARGANDO JSON DE CADA CIUDAD ===\n");

            for (String ciudad : ciudades) {
                String url = configuracion.getProperty(ciudad);
                String rutaArchivo = "src/resources/" + ciudad + ".json";
                
                
                System.out.println("Descargando JSON de: " + ciudad);
                System.out.println("URL: " + url);
    			   			

                try {
                    // Descargar y guardar el JSON
                	descargarYFormatearJSON(url, "src/resources/" + ciudad + ".json");
                    System.out.println("Archivo guardado como: " + ciudad + ".json");
                    
                    leerDatosJSON(rutaArchivo);
                    
                    
                } catch (IOException e) {
                    System.out.println("Error al descargar " + ciudad + ": " + e.getMessage());
                }

                System.out.println("-------------------------------");
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
    }

    
    private static void descargarYFormatearJSON(String urlStr, String rutaArchivo) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // Leemos directamente el JSON desde la URL
        JsonNode json = mapper.readTree(new URL(urlStr));

        // Guardamos el JSON con formato bonito (pretty-printed)
        mapper.writerWithDefaultPrettyPrinter().writeValue(new java.io.File(rutaArchivo), json);
    }
    
    public static void leerDatosJSON(String rutaArchivo) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            JsonNode root = mapper.readTree(new java.io.File(rutaArchivo));
            JsonNode city = root.get("city");
            String nombreCiudad;
            String fecha;
            String minTemp;
            String maxTemp;
            int codigoIcono;

            if (city != null) {
                nombreCiudad = city.get("cityName").asText();
                
                JsonNode pronosticos = city.get("forecast");
                JsonNode pronosticoDia = pronosticos.get("forecastDay");
                
                	for(JsonNode dia : pronosticoDia) {
                		fecha = dia.get("forecastDate").asText();
                		minTemp = dia.get("minTemp").asText();
                		maxTemp = dia.get("maxTemp").asText();
                		codigoIcono = dia.get("weatherIcon").asInt();
                		
                        System.out.println("Fecha: " + fecha + 
                                " | Min: " + minTemp + "°C" + 
                                " | Max: " + maxTemp + "°C");
                	}
        
            }

        } catch (IOException e) {
            System.out.println("Error al leer el JSON " + rutaArchivo + ": " + e.getMessage());
        }
    }
}
