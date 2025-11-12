package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class LeerConfig {

    public static void main(String[] args) {
        Properties configuracion = new Properties();

        try {
            // Cargar el archivo de configuración (en la raíz del proyecto)
            configuracion.load(new FileReader("src/resources/config.properties"));

            // Obtener todas las claves (ciudades)
            Set<String> ciudades = configuracion.stringPropertyNames();

            System.out.println("=== LISTA DE CIUDADES Y SUS URL JSON ===\n");

            // Recorrer todas las ciudades y mostrar sus URLs
            for (String ciudad : ciudades) {
                String url = configuracion.getProperty(ciudad);
                System.out.println("Ciudad: " + ciudad);
                System.out.println("URL: " + url);
                System.out.println("-------------------------------");
            }

        } catch (IOException e) {
            System.err.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
    }
}
