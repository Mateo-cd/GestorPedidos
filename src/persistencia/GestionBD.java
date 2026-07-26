package persistencia;

import logica.Pedido;
import logica.Producto;
import java.sql.*;
import java.util.ArrayList;
public class GestionBD {

    private static final String URL = "jdbc:sqlite:pedidos.db";

    public GestionBD() {
        crearTablas();
    }

    private void crearTablas() {
    	//Tabla pedidos
        String sql = "CREATE TABLE IF NOT EXISTS pedidos ("
                + "id INTEGER PRIMARY KEY,"
                + "pedido TEXT NOT NULL,"
        		+ "precio INTEGER NOT NULL,"
                + "fecha TEXT NOT NULL,"
                + "modalidad TEXT NOT NULL,"
                + "nombreCliente TEXT NOT NULL,"
                + "info TEXT"
                + ")";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creando tabla pedidos: " + e.getMessage());
        }
        //Tabla pedidos entregados
        String sql1 = "CREATE TABLE IF NOT EXISTS pedidos_entregados ("
                + "id INTEGER PRIMARY KEY,"
                + "pedido TEXT NOT NULL,"
        		+ "precio INTEGER NOT NULL,"
                + "fecha TEXT NOT NULL,"
                + "modalidad TEXT NOT NULL,"
                + "nombreCliente TEXT NOT NULL,"
                + "info TEXT"
                + ")";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql1);
        } catch (SQLException e) {
            System.out.println("Error creando tabla pedidos_entregados: " + e.getMessage());
        }
        //Tabla productos
        String sql2 = "CREATE TABLE IF NOT EXISTS productos ("
        	    + "nombre TEXT PRIMARY KEY,"
        		+ "tipo TEXT NOT NULL,"
        	    + "precio INTEGER NOT NULL,"
        	    + "fecha TEXT NOT NULL,"
        	    + "info TEXT"
        	    + ")";
;
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql2);
        } catch (SQLException e) {
            System.out.println("Error creando tabla productos: " + e.getMessage());
        }
    }

    public boolean agregarPedido(Pedido p) {
        boolean resultado = false;
        String sql = "INSERT INTO pedidos(id, pedido ,precio, fecha, modalidad, nombreCliente, info) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {
        	
        	pst.setInt(1,p.getId());
            pst.setString(2, p.getNombre());
            pst.setInt(3, p.getPrecio());
            pst.setString(4, p.getFecha());
            pst.setString(5, p.getModalidad());
            pst.setString(6, p.getNombreCliente());
            pst.setString(7, p.getInfo());

            int filas = pst.executeUpdate();
            resultado = filas > 0;

        } catch (SQLException e) {
            System.out.println("Error insertando pedido: " + e.getMessage());
        }

        return resultado;
    }
    
    public boolean agregarProducto(Producto p) {
        boolean resultado = false;
        String sql = "INSERT INTO productos(nombre ,tipo, precio, fecha, info) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, p.getNombre());
            pst.setString(2, p.getTipo());
            pst.setInt(3, p.getPrecio());
            pst.setString(4, p.getFecha());
            pst.setString(5, p.getInfo());
            
            int filas = pst.executeUpdate();
            resultado = filas > 0;

        } catch (SQLException e) {
            System.out.println("Error insertando producto: " + e.getMessage());
        }

        return resultado;
    }

    public boolean eliminarPedido(int id) {
        boolean resultado = false;
        String sql = "DELETE FROM pedidos WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            int filas = pst.executeUpdate();
            resultado = filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando pedido: " + e.getMessage());
        }

        return resultado;
    }
    public boolean eliminarEntregado(int id) {
        boolean resultado = false;
        String sql = "DELETE FROM pedidos_entregados WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            int filas = pst.executeUpdate();
            resultado = filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando pedido entregado: " + e.getMessage());
        }

        return resultado;
    }
    public boolean eliminarProducto(String nombre) {
        String sql = "DELETE FROM productos WHERE nombre = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, nombre);
            int filas = pst.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando producto: " + e.getMessage());
            return false;
        }

    }
    public ArrayList<Pedido> obtenerPedidos() {
        ArrayList<Pedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM pedidos";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getString("pedido"),
                    rs.getInt("precio"),
                    rs.getString("fecha"),
                    rs.getString("modalidad"),
                    rs.getString("nombreCliente") 
                );
                p.setInfo(rs.getString("info"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error obteniendo pedidos: " + e.getMessage());
        }

        return lista;
    }
    public boolean actualizarPedido(Pedido p) {
        String sql = "UPDATE pedidos SET pedido = ?, precio = ?, fecha = ?, modalidad = ?, nombreCliente = ?, info = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, p.getNombre());
            pst.setInt(2,p.getPrecio());
            pst.setString(3, p.getFecha());
            pst.setString(4, p.getModalidad());
            pst.setString(5, p.getNombreCliente());
            pst.setString(6, p.getInfo());
            pst.setInt(7, p.getId());

            int filas = pst.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizando pedido: " + e.getMessage());
            return false;
        }
    }
    public boolean actualizarProducto(Producto p) {
        String sql = "UPDATE productos SET tipo = ?, precio = ?, fecha = ?, info = ? WHERE nombre = ?";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, p.getTipo());
            pst.setInt(2,p.getPrecio());
            pst.setString(3, p.getFecha());
            pst.setString(4, p.getInfo());
            pst.setString(5,p.getNombre());
            int filas = pst.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizando producto: " + e.getMessage());
            return false;
        }
    }
    public boolean actualizarInfoPedido(Pedido p) {
        String sql = "UPDATE pedidos SET info = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL);
        	 PreparedStatement pst = conn.prepareStatement(sql)) {
        	
            pst.setString(1, p.getInfo());
            pst.setInt(2, p.getId());
            
            int filas = pst.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
        	System.out.println("Error actualizando información de pedido: " + e.getMessage());
            return false;
        }
    }
    public boolean actualizarInfoProducto(Producto p) {
        String sql = "UPDATE productos SET info = ? WHERE nombre = ?";

        try (Connection conn = DriverManager.getConnection(URL);
        	 PreparedStatement pst = conn.prepareStatement(sql)) {
        	
            pst.setString(1, p.getInfo());
            pst.setString(2, p.getNombre());
            
            int filas = pst.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
        	System.out.println("Error actualizando información de producto: " + e.getMessage());
            return false;
        }
    }
    public boolean agregarPedidoEntregado(Pedido p) {
        String sql = "INSERT INTO pedidos_entregados (id, pedido, precio, fecha, modalidad, nombreCliente, info) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setInt(1, p.getId());
            pst.setString(2, p.getNombre());
            pst.setInt(3, p.getPrecio());
            pst.setString(4, p.getFecha());
            pst.setString(5, p.getModalidad());
            pst.setString(6, p.getNombreCliente());
            pst.setString(7, p.getInfo());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
        	e.printStackTrace();
            System.out.println("Error entregando pedido: " + e.getMessage());
            return false;
        }
    }

	public ArrayList<Pedido> obtenerEntregados() {
		ArrayList<Pedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM pedidos_entregados";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pedido p = new Pedido(
                    rs.getInt("id"),
                    rs.getString("pedido"),
                    rs.getInt("precio"),
                    rs.getString("fecha"),
                    rs.getString("modalidad"),
                    rs.getString("nombreCliente")
                );
                p.setInfo(rs.getString("info"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error obteniendo pedidos entregados: " + e.getMessage());
        }

        return lista;
	}

	public ArrayList<Producto> obtenerProductos() {
		ArrayList<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                    rs.getString("nombre"),
                    rs.getString("tipo"),
                    rs.getInt("precio"),
                    rs.getString("fecha")
                );
                p.setInfo(rs.getString("info"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error obteniendo productos: " + e.getMessage());
        }

        return lista;
	}
}
