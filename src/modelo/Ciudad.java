package modelo;

public class Ciudad {

	private String nombre, fecha, maxTemp, minTemp;
	private int codigoIcono;
	
	public Ciudad(String nombre, String fecha, String maxTemp, String minTemp, int codigoIcono) {
		this.nombre = nombre;
		this.fecha = fecha;
		this.maxTemp = maxTemp;
		this.minTemp = minTemp;
		this.codigoIcono = codigoIcono;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getMaxTemp() {
		return maxTemp;
	}

	public void setMaxTemp(String maxTemp) {
		this.maxTemp = maxTemp;
	}

	public String getMinTemp() {
		return minTemp;
	}

	public void setMinTemp(String minTemp) {
		this.minTemp = minTemp;
	}

	public int getCodigoIcono() {
		return codigoIcono;
	}

	public void setCodigoIcono(int codigoIcono) {
		this.codigoIcono = codigoIcono;
	}
}
