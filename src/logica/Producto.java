package logica;

public class Producto {
	private String nombre;
	private String tipo;
	private int precio;
	private String fecha;
	private String info = "";
	
	public Producto(String nombre,String tipo, int precio, String fecha) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
		this.fecha = fecha;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio = precio;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String toString() {
		return nombre+" "+tipo+" "+precio+"$ "+fecha;
	}
	public String getInfo() {
		return info;
	}
	public void setInfo(String info) {
		this.info = info;
	}
}
