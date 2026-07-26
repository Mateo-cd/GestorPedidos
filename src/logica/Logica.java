package logica;

import persistencia.GestionBD;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class Logica {

    private GestionBD gestionBD;

    public Logica() {
        gestionBD = new GestionBD();
    }

    public boolean agregarPedido(String pedido,int precio, String fecha, String tipoEntrega, String nombreCliente) {
        boolean resultado = false;
        if (pedido == null || pedido.trim().isEmpty() ||
            fecha == null || fecha.trim().isEmpty() ||
            tipoEntrega == null || tipoEntrega.trim().isEmpty() ||
            nombreCliente == null || nombreCliente.trim().isEmpty() || precio < 0){
            resultado = false;
        } else {
            Pedido p = new Pedido(buscarIdLibrePedido(),pedido, precio, fecha, tipoEntrega, nombreCliente);
            resultado = gestionBD.agregarPedido(p);
        }
        return resultado;
    }
    public boolean agregarProducto(String nombre,String tipo,int precio, String fecha) {
        boolean resultado = false;
        if (nombre == null || nombre.isBlank() ||
            fecha == null || fecha.isBlank() ||
        	tipo == null || tipo.isBlank() ||
        	precio < 0)
            resultado = false;
         else {
        	 if (!existeProducto(nombre)) {
        		 Producto p = new Producto(nombre,tipo, precio, fecha);
        		 resultado = gestionBD.agregarProducto(p);
        	 }
        }
        return resultado;
    }
    public boolean marcarEntregado(Pedido p) {
    	int id = p.getId();
    	while (buscarEntregado(p.getId())!=null) {
    		p.setId(p.getId()+1);
    	}
    	boolean resultado = true;
        if (!gestionBD.agregarPedidoEntregado(p))
            resultado = false;
        else
        	if (!gestionBD.eliminarPedido(id)) {
        		gestionBD.eliminarEntregado(p.getId());
        		resultado = false;	
        	}
        return resultado;
    }
    public boolean eliminarEntregado(int id) {
        boolean resultado = false;
        if (id <= 0) {
            resultado = false;
        } else {
            resultado = gestionBD.eliminarEntregado(id);
        }
        return resultado;
    }
    public boolean eliminarPedido(int id) {
        boolean resultado = false;
        if (id <= 0) {
            resultado = false;
        } else {
            resultado = gestionBD.eliminarPedido(id);
        }
        return resultado;
    }
    public boolean eliminarProducto(String nombre) {
        boolean resultado = false;
        if (!nombre.isBlank()) {
            resultado = gestionBD.eliminarProducto(nombre);
        }
        return resultado;
    }
    public ArrayList<Pedido> obtenerPedidos() {
        return gestionBD.obtenerPedidos();
    }
    public ArrayList<Pedido> obtenerEntregados() {
        return gestionBD.obtenerEntregados();
    }
    public ArrayList<Producto> obtenerProductos() {
        return gestionBD.obtenerProductos();
    }
    public int buscarIdLibrePedido() {
        int id = 1;
        boolean ocupado;
        do{
        	ocupado = false;
            // Buscar en pedidos
            for (Pedido p : gestionBD.obtenerPedidos()) {
                if (p.getId() == id) {
                    ocupado = true;
                    id++;
                    break;
                }
            }

        }while(ocupado);
        return id;
    }
    public int buscarIdLibreEntregado(Pedido p) {
        int id = p.getId();
        boolean ocupado;
        do{
        	ocupado = false;
            // Buscar en pedidos
            for (Pedido a : gestionBD.obtenerEntregados()) {
                if (a.getId() == id) {
                    ocupado = true;
                    id++;
                    break;
                }
            }

        }while(ocupado);
        p.setId(id);
        return id;
    }
    public boolean existeProducto(String nombre) {
    	boolean resultado = false;
    	for (Producto p : gestionBD.obtenerProductos()) {
    		if (p.getNombre().equalsIgnoreCase(nombre))
    			resultado = true;
    	}
    	return resultado;
    }
    public Pedido buscarPedido(int id) {
    	Pedido pedido = null;
    	for (Pedido p:gestionBD.obtenerPedidos()) {
    		if (p.getId() == id) {
    			pedido = p;
    		}
    	}
    	return pedido;
    }
    public Pedido buscarEntregado(int id) {
    	Pedido pedido = null;
    	for (Pedido p:gestionBD.obtenerEntregados()) {
    		if (p.getId() == id) {
    			pedido = p;
    		}
    	}
    	return pedido;
    }
    public Producto buscarProducto(String nombre) {
    	Producto producto = null;
    	for (Producto p:gestionBD.obtenerProductos()) {
    		if (p.getNombre().equalsIgnoreCase(nombre)) {
    			producto = p;
    		}
    	}
    	return producto;
    }
    public boolean actualizarPedido(Pedido p) {
    	return gestionBD.actualizarPedido(p);
    }
    public boolean actualizarProducto(Producto p) {
    	return gestionBD.actualizarProducto(p);
    }
    public boolean actualizarInfoPedido(Pedido p) {
    	return gestionBD.actualizarInfoPedido(p);
    }
    public boolean actualizarInfoProducto(Producto p) {
    	return gestionBD.actualizarInfoProducto(p);
    }
}
