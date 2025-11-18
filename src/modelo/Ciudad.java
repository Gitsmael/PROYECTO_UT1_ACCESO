package modelo;

import java.util.ArrayList;
import java.util.List;

public class Ciudad {

    private String nombre;
    private List<Pronostico> pronosticos = new ArrayList<>();

    // Clase interna para no crear más archivos
    public static class Pronostico {
        private String fecha;
        private String maxTemp;
        private String minTemp;
        private int codigoIcono;

        public Pronostico(String fecha, String maxTemp, String minTemp, int codigoIcono) {
            this.fecha = fecha;
            this.maxTemp = maxTemp;
            this.minTemp = minTemp;
            this.codigoIcono = codigoIcono;
        }

        public String getFecha() { return fecha; }
        public String getMaxTemp() { return maxTemp; }
        public String getMinTemp() { return minTemp; }
        public int getCodigoIcono() { return codigoIcono; }
    }

    public Ciudad(String nombre) {
        this.nombre = nombre;
    }

    public void addPronostico(Pronostico p) {
        pronosticos.add(p);
    }

    public String getNombre() { return nombre; }
    public List<Pronostico> getPronosticos() { return pronosticos; }
}