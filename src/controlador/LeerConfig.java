package controlador;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class LeerConfig {

    public static void main(String[] args) {
        // Crear objeto Properties
        Properties configuracion = new Properties();

        try {
            // Cargar el archivo de configuración
            configuracion.load(new FileReader("src/config.properties"));

            // Obtener la lista de ciudades (claves del archivo)
            Set<String> ciudades = configuracion.stringPropertyNames();

            System.out.println("=== Ciudades disponibles ===");
            for (String ciudad : ciudades) {
                System.out.println("- " + ciudad);
            }

            // Ejemplo: obtener la URL JSON de una ciudad concreta
            String ciudadBuscada = "belem"; // puedes cambiarlo por otra
            String fichero = configuracion.getProperty(ciudadBuscada);

            if (fichero != null) {
                System.out.println("\nURL JSON para " + ciudadBuscada + ":");
                System.out.println(fichero);
            } else {
                System.out.println("\nLa ciudad '" + ciudadBuscada + "' no está en el archivo de configuración.");
            }

        } catch (IOException e) {
            System.err.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
    }
}
