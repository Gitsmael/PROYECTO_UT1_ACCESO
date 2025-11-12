package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class LeerConfig {

    public static void main(String[] args) {
        Properties configuracion = new Properties();

        try {
            // Cargar el archivo de configuración (en la raíz del proyecto)
            configuracion.load(new FileReader("src/resources/config.properties"));

            // Obtener todas las claves (ciudades)
            Set<String> ciudades = configuracion.stringPropertyNames();
            

            System.out.println("=== LISTA DE CIUDADES Y SUS URL JSON ===\n");
            //PropertyName es la ciudad y property es la url
            // Recorrer todas las ciudades y mostrar sus URLs
            for (String ciudad : ciudades) {
                String url = configuracion.getProperty(ciudad);
                System.out.println("Ciudad: " + ciudad);
                System.out.println("URL: " + url);
                System.out.println("-------------------------------");
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
    }
}
