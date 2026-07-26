package logica;

public class Pedido {
    private int id;
    private String pedido;
    private int precio;
	private String fecha;
    private String modalidad; // "Domicilio" o "Retiro"
    private String nombreCliente;
    private String info = "";
    
    public Pedido(int id, String pedido, int precio, String fecha, String modalidad, String nombreCliente) {
        this.id = id;
        this.pedido = pedido;
        this.precio = precio;
        this.fecha = fecha;
        this.modalidad = modalidad;
        this.nombreCliente = nombreCliente;
    }
    public Pedido() {
    	
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return pedido;
    }

    public void setNombre(String nombreComida) {
        this.pedido = nombreComida;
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

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String tipoEntrega) {
        this.modalidad = tipoEntrega;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }
    
    @Override
    public String toString() {
        return id + " " + pedido + "  " + precio +"  "+ fecha + "  " + modalidad + "  " + nombreCliente;
    }
}
