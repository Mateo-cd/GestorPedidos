package gui;

import logica.Logica;
import logica.Pedido;
import logica.Producto;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.colorchooser.DefaultColorSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicTabbedPaneUI.TabbedPaneLayout;
import javax.swing.table.*;

import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.util.List;

public class GUI extends JFrame {

	private Logica gestor;
	private JTable tablaPedidos;
	private JTable tablaProductos;
	private JTable tablaEntregados;
	private DefaultTableModel modeloPedidos;
	private DefaultTableModel modeloProductos;
	private DefaultTableModel modeloEntregados;
	private JLabel lblDetalle;
	private int hoverRow = -1;
	private int hoverCol = -1;
	private JPanel panelPrincipal;
	private JPanel panelPedidos;
	private JPanel panelEntregados;
	private JPanel panelProductos;
	private JPanel panelInfoPedidos;
	private JPanel panelInfoProductos;
	private JPanel panelInfoEntregados;
	private JPanel barraLateral;
	TableRowSorter<DefaultTableModel> sorterPedidos;
	TableRowSorter<DefaultTableModel> sorterProductos;
	TableRowSorter<DefaultTableModel> sorterEntregados;
	private JTextArea txtInfoPedidos;
	private JTextArea txtInfoProductos;
	private JTextArea txtInfoEntregados;
	boolean cargandoInfo = false;
	public GUI() {

		UIManager.put("OptionPane.cancelButtonText", "Cancelar");
		UIManager.put("OptionPane.okButtonText", "Aceptar");
		UIManager.put("OptionPane.yesButtonText", "Sí");
		UIManager.put("OptionPane.noButtonText", "No");
		UIManager.put("Table.focusCellHighlightBorder", BorderFactory.createLineBorder(new Color(240,240,240), 2)); // Borde de la celda al seleccionarla
		gestor = new Logica();
		setIconImage(new ImageIcon(getClass().getResource("/logo.jpg")).getImage());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(760, 450);
		setLocationRelativeTo(null);
		setResizable(false);

		setLayout(null);

		lblDetalle = new JLabel();
		lblDetalle.setBounds(210, 320, 350, 20);
		lblDetalle.setForeground(Color.white);
		// Información adicional	
		txtInfoPedidos = new JTextArea(4, 30);
	    txtInfoPedidos.setLineWrap(true);
	    txtInfoPedidos.setWrapStyleWord(true);
	    txtInfoPedidos.setEnabled(true);
	
	    txtInfoProductos = new JTextArea(4, 30);
	    txtInfoProductos.setLineWrap(true);
	    txtInfoProductos.setWrapStyleWord(true);
	    txtInfoProductos.setEnabled(true);
	    
	    txtInfoEntregados = new JTextArea(4, 30);
	    txtInfoEntregados.setLineWrap(true);
	    txtInfoEntregados.setWrapStyleWord(true);
	    txtInfoEntregados.setEnabled(true);
	    txtInfoEntregados.setEditable(false);
	    
		// Paneles
		panelPedidos = crearPanelPedidos();
		panelEntregados = crearPanelEntregados();
		panelProductos = crearPanelProductos();
		barraLateral = crearBarraLateral();
		for (JTable tabla : new JTable[] { tablaPedidos, tablaProductos, tablaEntregados }) {
			tabla.setRowSelectionAllowed(true);
			tabla.setColumnSelectionAllowed(true);
			tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			tabla.setFillsViewportHeight(true);
			tabla.setBackground(new Color(92, 117, 86));
			tabla.setBorder(BorderFactory.createLineBorder(Color.black, 1));
			tabla.getTableHeader().setBackground(new Color(255, 240, 212));
		}
		   
		barraLateral.setBounds(0, 0, 180, 450); 
		add(barraLateral);
		panelPrincipal = new JPanel();
		panelPrincipal.setLayout(new BorderLayout());
		panelPrincipal.setBounds(180, 0, 580, 450);
		
		barraLateral.setBounds(0, 0, 180, 450); 
		add(barraLateral);
		panelPrincipal = new JPanel();
		panelPrincipal.setLayout(new BorderLayout());
		panelPrincipal.setBounds(180, 0, 580, 450);
		
		add(panelPrincipal);
		setVisible(true);
		mostrarPanelPedidos();
	}
// Metodos
	public JPanel crearBarraLateral() {
		JLabel[] seleccionado = new JLabel[] { null };
		barraLateral = new JPanel();
		barraLateral.setLayout(null);
		barraLateral.setPreferredSize(new Dimension(180, 0));
		barraLateral.setBackground(new Color(184, 184, 184));

		// Botones de menú
		JLabel btnPedidos = new JLabel(" Pedidos", SwingConstants.LEFT);
		JLabel btnEntregados = new JLabel(" Pedidos Entregados", SwingConstants.LEFT);
		JLabel btnProductos = new JLabel(" Productos", SwingConstants.LEFT);

		btnPedidos.setBounds(0, 0, 180, 50);
		btnEntregados.setBounds(0, 50, 180, 50);
		btnProductos.setBounds(0, 100, 180, 50);
		for (JLabel lbl : new JLabel[] { btnPedidos, btnEntregados, btnProductos }) {
			lbl.setOpaque(true);
			lbl.setBackground(new Color(200, 200, 200));
			lbl.setFont(new Font("Arial", Font.PLAIN, 16));
			lbl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
			lbl.setHorizontalAlignment(SwingConstants.CENTER);
			lbl.setVerticalAlignment(SwingConstants.CENTER);
			lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
			lbl.addMouseListener(new java.awt.event.MouseAdapter() {

				public void mouseReleased(MouseEvent e) {
					if (seleccionado[0] != null && seleccionado[0] != lbl) {
						seleccionado[0].setBackground(new Color(200, 200, 200));
						seleccionado[0].setForeground(UIManager.getColor("Label.foreground"));
					}

					seleccionado[0] = lbl;
					if (lbl == btnPedidos) {
						tablaProductos.clearSelection();
						tablaPedidos.clearSelection();
						tablaEntregados.clearSelection();
						mostrarPanelPedidos();
					}
					else if (lbl == btnEntregados) {
						tablaProductos.clearSelection();
						tablaPedidos.clearSelection();
						tablaEntregados.clearSelection();
						mostrarPanelEntregados();
					}
					else {
						tablaProductos.clearSelection();
						tablaPedidos.clearSelection();
						tablaEntregados.clearSelection();
						mostrarPanelProductos();
					}

					lbl.setBackground(new Color(82, 82, 82));
					lbl.setForeground(new Color(240, 240, 240));
				}

				@Override
				public void mouseEntered(java.awt.event.MouseEvent evt) {
					if (lbl != seleccionado[0]) {
						lbl.setBackground(new Color(173, 173, 173));
					}
				}

				@Override
				public void mouseExited(java.awt.event.MouseEvent evt) {
					if (lbl != seleccionado[0]) {
						lbl.setBackground(new Color(200, 200, 200));
					}
				}
			});

			barraLateral.add(lbl);
		}
		btnPedidos.setBackground(new Color(82, 82, 82));
		btnPedidos.setForeground(new Color(240, 240, 240));
		seleccionado[0] = btnPedidos;
		// ENLACES
		JLabel linkInstagram = new JLabel("Instagram");
		linkInstagram.setCursor(new Cursor(Cursor.HAND_CURSOR));
		linkInstagram.setForeground(new Color(51, 93, 145));
		linkInstagram.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					Desktop.getDesktop().browse(new URI("https://www.instagram.com/lo_deyaque/"));
				} catch (Exception ex) {
					lblDetalle.setText("No se ha podido abrir Instagram");
					ex.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				linkInstagram.setForeground(new Color(30, 144, 255));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				linkInstagram.setForeground(new Color(51, 93, 145));
			}
		});

		JLabel linkFacebook = new JLabel("Facebook");
		linkFacebook.setCursor(new Cursor(Cursor.HAND_CURSOR));
		linkFacebook.setForeground(new Color(51, 93, 145));
		linkFacebook.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					Desktop.getDesktop()
							.browse(new URI("https://www.facebook.com/profile.php?id=100091366849989&locale=es_LA"));
				} catch (Exception ex) {
					lblDetalle.setText("No se ha podido abrir Facebook");
					ex.printStackTrace();
				}
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				linkFacebook.setForeground(new Color(30, 144, 255));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				linkFacebook.setForeground(new Color(51, 93, 145));
			}
		});

		// Posición de los links
		linkInstagram.setBounds(20, 380, 58, 15);
		linkFacebook.setBounds(100, 380, 55, 15);

		barraLateral.add(linkInstagram);
		barraLateral.add(linkFacebook);

		return barraLateral;
	}
// setBorder
	// Panel pedidos
	public JPanel crearPanelPedidos() {
		Color btnColorOriginal = new JButton().getBackground();
		panelPedidos = new JPanel();
		panelPedidos.setLayout(null);
		panelPedidos.setBackground(new Color(82, 27, 27));
		SwingUtilities.invokeLater(() -> panelPrincipal.requestFocusInWindow());
		String[] columnas = { "ID", "Pedido", "Precio", "Fecha", "Entrega", "Cliente" };
		modeloPedidos = new DefaultTableModel(columnas, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tablaPedidos = new JTable(modeloPedidos) {
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component c = super.prepareRenderer(renderer, row, column);
				if (row == hoverRow && column == hoverCol) {
					c.setBackground(new Color(176, 224, 164));
					c.setForeground(Color.black);
				} else {
					c.setBackground(new Color(58, 92, 58));
					c.setForeground(new Color(240, 240, 240));
				}

				return c;
			}
		}; 
		
		JScrollPane scrollInfoPedidos = new JScrollPane(txtInfoPedidos);
	    scrollInfoPedidos.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
	    panelInfoPedidos = new JPanel(new BorderLayout(5,5));
	    JLabel info = new JLabel("Detalles:");
	    info.setForeground(new Color(240,240,240));
	    panelInfoPedidos.add(info, BorderLayout.NORTH);
	    panelInfoPedidos.add(scrollInfoPedidos, BorderLayout.CENTER);
	    panelInfoPedidos.setBackground(new Color(82, 27, 27));
	    panelInfoPedidos.setBounds(20,338,260,70);
	    panelPedidos.add(panelInfoPedidos);
	    panelInfoPedidos.setVisible(false);
		DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
		centrado.setHorizontalAlignment(SwingConstants.CENTER);
		tablaPedidos.getColumnModel().getColumn(0).setPreferredWidth(25); // ID
		tablaPedidos.getColumnModel().getColumn(2).setPreferredWidth(45); // Precio
		tablaPedidos.getColumnModel().getColumn(3).setPreferredWidth(45); // Fecha
		tablaPedidos.getColumnModel().getColumn(4).setPreferredWidth(55); // Modalidad
		tablaPedidos.getColumnModel().getColumn(0).setCellRenderer(centrado); // Centrar ID
		tablaPedidos.getColumnModel().getColumn(2).setCellRenderer(centrado);
		tablaPedidos.getColumnModel().getColumn(3).setCellRenderer(centrado);
		tablaPedidos.getColumnModel().getColumn(4).setCellRenderer(centrado);
		tablaPedidos.getColumnModel().getColumn(5).setCellRenderer(centrado);
		JScrollPane scrollTablaPedidos = new JScrollPane(tablaPedidos);
		scrollTablaPedidos.setBounds(210, 20, 340, 300);
		scrollTablaPedidos.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240), 1));

		tablaPedidos.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() != 2)
					return;
				if (tablaPedidos.getSelectedRow() == -1 || tablaPedidos.getSelectedColumn() == -1)
					return;
				int fila = tablaPedidos.getSelectedRow();
				int col = tablaPedidos.getSelectedColumn();
				if (col != 0) {
					String nuevo = "";
					String valorActual = tablaPedidos.getValueAt(fila, col).toString();
					String dato = tablaPedidos.getModel().getColumnName(col);
					JComboBox<String> cbModalidad = new JComboBox<>(new String[] { "Delivery", "Retiro" });
					if (dato.equalsIgnoreCase("precio") || dato.equalsIgnoreCase("pedido")
							|| dato.equalsIgnoreCase("cliente"))
						nuevo = (String) JOptionPane.showInputDialog(null,
								"Nuevo " + tablaPedidos.getModel().getColumnName(col) + ":",
								"Modificar " + dato.toLowerCase(), JOptionPane.PLAIN_MESSAGE, null, null, valorActual);
					else if (!dato.equalsIgnoreCase("entrega")) {
						nuevo = (String) JOptionPane.showInputDialog(null,
								"Nueva " + tablaPedidos.getModel().getColumnName(col) + ":",
								"Modificar " + dato.toLowerCase(), JOptionPane.PLAIN_MESSAGE, null, null, valorActual);
						;
					} else {
						cbModalidad.setSelectedItem(valorActual);
						JOptionPane.showConfirmDialog(null, cbModalidad, "Nueva modalidad",
								JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
						nuevo = (String) cbModalidad.getSelectedItem();
					}
					if (nuevo != null && !nuevo.isBlank()) {
						tablaPedidos.setValueAt(nuevo, fila, col);

						// guardar cambio
						Pedido p = new Pedido(Integer.parseInt(tablaPedidos.getValueAt(fila, 0).toString()), // ID
								tablaPedidos.getValueAt(fila, 1).toString(), // Pedido
								Integer.parseInt(tablaPedidos.getValueAt(fila, 2).toString()), // Precio
								tablaPedidos.getValueAt(fila, 3).toString(), // Fecha
								tablaPedidos.getValueAt(fila, 4).toString(), // Modalidad
								tablaPedidos.getValueAt(fila, 5).toString() // Nombre del Cliente
						);
						if (!gestor.actualizarPedido(p)) {
							lblDetalle.setText("No se pudo modificar " + tablaPedidos.getValueAt(fila, 1).toString());
							actualizarPedidos();
						}
					}
				} else
					lblDetalle.setText("El ID de un pedido no se puede modificar");

			}

			public void mouseExited(MouseEvent e) {
				hoverRow = -1;
				hoverCol = -1;
			}
		});
		tablaPedidos.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				hoverRow = tablaPedidos.rowAtPoint(e.getPoint());
				hoverCol = tablaPedidos.columnAtPoint(e.getPoint());
				tablaPedidos.repaint();
			}
		});
		// Listener para filas
		tablaPedidos.getSelectionModel().addListSelectionListener(e -> {
			int fila = tablaPedidos.getSelectedRow();
			if(fila == -1) {
				panelInfoPedidos.setVisible(false);
	        	return;
			}
			if (!e.getValueIsAdjusting()) {
				verSeleccionado(tablaPedidos);
			}
			cargandoInfo = true;
			int id = Integer.parseInt(tablaPedidos.getValueAt(fila, 0).toString());
		    String infoPedido = gestor.buscarPedido(id).getInfo();
		    txtInfoPedidos.setText(infoPedido);
		    cargandoInfo = false;

		    panelInfoPedidos.setVisible(true);
		    txtInfoPedidos.setVisible(true);
		});
		// Listener para columnas
		tablaPedidos.getColumnModel().getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				verSeleccionado(tablaPedidos);
			}
		});
		txtInfoPedidos.getDocument().addDocumentListener(new DocumentListener() {
		    @Override
		    public void insertUpdate(DocumentEvent e) { guardar(); }
		    @Override
		    public void removeUpdate(DocumentEvent e) { guardar(); }
		    @Override
		    public void changedUpdate(DocumentEvent e) {}

		    private void guardar() {
		        if (cargandoInfo) return;

		        int fila = tablaPedidos.getSelectedRow();
		        if (fila == -1) return;

		        int id = Integer.parseInt(tablaPedidos.getValueAt(fila,0).toString());
		        
		        Pedido p = gestor.buscarPedido(id);
		        p.setInfo(txtInfoPedidos.getText());
		        gestor.actualizarInfoPedido(p);
		    }
		});	
		JViewport viewport = scrollTablaPedidos.getViewport();
		viewport.setOpaque(false);
		scrollTablaPedidos.setOpaque(false);

		panelPedidos.add(scrollTablaPedidos);

		// Boton agregar
		JButton btnAgregar = new JButton("Nuevo Pedido");
		btnAgregar.setBounds(20, 20, 150, 30);
		btnAgregar.addActionListener(e -> {
			AgregarPedido();
		});
		panelPedidos.add(btnAgregar);
		// Boton eliminar
		JButton btnEliminar = new JButton("Eliminar Pedido");
		btnEliminar.setBounds(20, 70, 150, 30);
		btnEliminar.addActionListener(e -> {
			eliminarPedido();
		});
		// Boton Entregado
		JButton btnEntregado = new JButton("Entregado");
		btnEntregado.setBounds(20, 120, 150, 30);
		btnEntregado.addActionListener(e -> {
			entregar();
		});
		// Boton actualizar
		JButton btnActualizar = new JButton("Actualizar Lista");
		btnActualizar.setBounds(20, 170, 150, 30);
		btnActualizar.addActionListener(e -> {
			actualizarPedidos();
		});
		for (JButton boton : new JButton[] { btnAgregar, btnEliminar, btnEntregado, btnActualizar }) {
			boton.addMouseListener(new MouseAdapter() {
				public void mouseEntered(MouseEvent e) {
					boton.setBackground(new Color(68, 82, 57));
					boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
					boton.setBorder(BorderFactory.createLineBorder(Color.white, 2));
					boton.setForeground(new Color(240, 240, 240));
				}

				public void mouseExited(MouseEvent e) {
					boton.setBackground(btnColorOriginal);
					boton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
					boton.setForeground(Color.black);
					boton.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
				}
			});
			panelPedidos.add(boton);
		}
		// Filtro
		JLabel lblFiltrar = new JLabel("Buscar por:");
		lblFiltrar.setForeground(Color.WHITE);
		lblFiltrar.setBounds(20, 220, 70, 25);
		panelPedidos.add(lblFiltrar);

		JComboBox<String> tipoFiltro = new JComboBox<>(
				new String[] { "ID", "Pedido", "Precio", "Fecha", "Entrega", "Cliente" });
		tipoFiltro.setBounds(90, 220, 90, 25);
		panelPedidos.add(tipoFiltro);

		JTextField txtFiltro = new JTextField();
		txtFiltro.setBounds(20, 250, 160, 25);
		panelPedidos.add(txtFiltro);

		sorterPedidos = new TableRowSorter<>(modeloPedidos);
		tablaPedidos.setRowSorter(sorterPedidos);

		txtFiltro.getDocument().addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e) {
				filtrar();
			}

			public void removeUpdate(DocumentEvent e) {
				filtrar();
			}

			public void changedUpdate(DocumentEvent e) {
				filtrar();
			}

			private void filtrar() {
				String texto = txtFiltro.getText();
				int col = tipoFiltro.getSelectedIndex();
				if (col >= 0)
					sorterPedidos.setRowFilter(RowFilter.regexFilter("(?i)" + texto, col));
			}
		});

		return panelPedidos;
	}

	// Panel entregados
	public JPanel crearPanelEntregados() {
		panelEntregados = new JPanel();
		panelEntregados.setLayout(null);
		panelEntregados.setBackground(new Color(82, 27, 27));

		JScrollPane scrollInfoEntregados = new JScrollPane(txtInfoEntregados);
	    scrollInfoEntregados.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
	    panelInfoEntregados = new JPanel(new BorderLayout(5,5));
	    JLabel info = new JLabel("Detalles:");
	    info.setForeground(new Color(240,240,240));
	    panelInfoEntregados.add(info, BorderLayout.NORTH);
	    panelInfoEntregados.add(scrollInfoEntregados, BorderLayout.CENTER);
	    panelInfoEntregados.setBackground(new Color(82, 27, 27));
	    panelInfoEntregados.setBounds(20,338,260,70);
	    panelInfoEntregados.setVisible(false);
	    panelEntregados.add(panelInfoEntregados);
	    
		// Tabla
		String[] columnas = { "ID", "Pedido", "Precio", "Fecha", "Entrega", "Cliente" };
		modeloEntregados = new DefaultTableModel(columnas, 0) {
			@Override
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};

		for (Pedido p : gestor.obtenerEntregados()) {
			modeloEntregados.addRow(new Object[] { p.getId(), p.getNombre(), p.getPrecio(), p.getFecha(),
					p.getModalidad(), p.getNombreCliente() });
		}

		tablaEntregados = new JTable(modeloEntregados) {
			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component c = super.prepareRenderer(renderer, row, column);
				if (row == hoverRow && column == hoverCol) {
					c.setBackground(new Color(176, 224, 164));
					c.setForeground(Color.black);
				} else {
					c.setBackground(new Color(58, 92, 58));
					c.setForeground(new Color(240, 240, 240));
				}
				return c;
			}
		}; 
		// renderer
		tablaEntregados.addMouseListener(new MouseAdapter() {
			public void mouseExited(MouseEvent e) {
				hoverRow = -1;
				hoverCol = -1;
			}
		});
		tablaEntregados.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				hoverRow = tablaEntregados.rowAtPoint(e.getPoint());
				hoverCol = tablaEntregados.columnAtPoint(e.getPoint());
				tablaEntregados.repaint();
			}
		});
		DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
		centrado.setHorizontalAlignment(SwingConstants.CENTER);
		tablaEntregados.getColumnModel().getColumn(0).setPreferredWidth(25); // ID
		tablaEntregados.getColumnModel().getColumn(2).setPreferredWidth(45); // Precio
		tablaEntregados.getColumnModel().getColumn(3).setPreferredWidth(45); // Fecha
		tablaEntregados.getColumnModel().getColumn(4).setPreferredWidth(55); // Modalidad
		tablaEntregados.getColumnModel().getColumn(0).setCellRenderer(centrado); // Centrar ID
		tablaEntregados.getColumnModel().getColumn(2).setCellRenderer(centrado);
		tablaEntregados.getColumnModel().getColumn(3).setCellRenderer(centrado);
		tablaEntregados.getColumnModel().getColumn(4).setCellRenderer(centrado);
		tablaEntregados.getColumnModel().getColumn(5).setCellRenderer(centrado);
		tablaEntregados.getColumnModel().getColumn(0).setCellRenderer(new DefaultTableCellRenderer() {
			{
				setHorizontalAlignment(SwingConstants.CENTER);
			}
		});
		// Listener para filas
		tablaEntregados.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				verSeleccionado(tablaEntregados);
			}
			int fila = tablaEntregados.getSelectedRow();
			if(fila == -1) {
				panelInfoEntregados.setVisible(false);
	        	return;
			}
			panelInfoEntregados.setVisible(true);
			cargandoInfo = true;
			int id = Integer.parseInt(tablaEntregados.getValueAt(fila,0).toString());
		    String infoEntregados = gestor.buscarEntregado(id).getInfo();
		    txtInfoEntregados.setText(infoEntregados);
		    cargandoInfo = false;

		});
		// Listener para columnas
		tablaEntregados.getColumnModel().getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				verSeleccionado(tablaEntregados);
			}
		});

		// Scroll
		JScrollPane scrollTablaEntregados = new JScrollPane(tablaEntregados);
		scrollTablaEntregados.setBounds(210, 20, 340, 300);
		scrollTablaEntregados.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240), 1));
		panelEntregados.add(scrollTablaEntregados);
		// Botón Eliminar
		JButton btnEliminar = new JButton("Eliminar Pedido");
		btnEliminar.setBounds(20, 50, 160, 30);
		btnEliminar.addActionListener(e -> {
			eliminarEntregado();
		});
		panelEntregados.add(btnEliminar);
		// Botón Actualizar
		JButton btnActualizar = new JButton("Actualizar Lista");
		btnActualizar.setBounds(20, 150, 160, 30);
		btnActualizar.addActionListener(e -> actualizarEntregados());
		panelEntregados.add(btnActualizar);
		// Boton Limpiar
		JButton btnLimpiarEntregados = new JButton("Limpiar Lista");
		btnLimpiarEntregados.setBounds(20, 100, 160, 30);
		panelEntregados.add(btnLimpiarEntregados);
		btnLimpiarEntregados.addActionListener(e -> {
			int confirmar = JOptionPane.showConfirmDialog(this, "¿Borrar la lista de Pedidos entregados?",
					"Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
			if (confirmar == JOptionPane.YES_OPTION) {
				for (Pedido p : gestor.obtenerEntregados()) {
					gestor.eliminarEntregado(p.getId());
				}
				actualizarEntregados();
			}
		});
		for (JButton boton : new JButton[] { btnActualizar, btnLimpiarEntregados, btnEliminar }) {
			boton.addMouseListener(new MouseAdapter() {
				public void mouseEntered(MouseEvent e) {
					boton.setBackground(new Color(68, 82, 57));
					boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
					boton.setBorder(BorderFactory.createLineBorder(Color.white, 2));
					boton.setForeground(new Color(240, 240, 240));
				}

				public void mouseExited(MouseEvent e) {
					boton.setBackground(new JButton().getBackground());
					boton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
					boton.setForeground(Color.black);
					boton.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
				}
			});
		}
		// Filtro
		JLabel lblFiltrar = new JLabel("Buscar por:");
		lblFiltrar.setForeground(Color.WHITE);
		lblFiltrar.setBounds(20, 200, 70, 25);
		panelEntregados.add(lblFiltrar);

		JComboBox<String> tipoFiltro = new JComboBox<>(
				new String[] { "ID", "Pedido", "Precio", "Fecha", "Entrega", "Cliente" });
		tipoFiltro.setBounds(90, 200, 90, 25);
		panelEntregados.add(tipoFiltro);

		JTextField txtFiltro = new JTextField();
		txtFiltro.setBounds(20, 230, 160, 25);
		panelEntregados.add(txtFiltro);
		sorterEntregados = new TableRowSorter<>(modeloEntregados);
		tablaEntregados.setRowSorter(sorterEntregados);

		txtFiltro.getDocument().addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e) {
				filtrar();
			}

			public void removeUpdate(DocumentEvent e) {
				filtrar();
			}

			public void changedUpdate(DocumentEvent e) {
				filtrar();
			}

			private void filtrar() {
				String texto = txtFiltro.getText();
				int col = tipoFiltro.getSelectedIndex();
				if (col >= 0)
					sorterEntregados.setRowFilter(RowFilter.regexFilter("(?i)" + texto, col));
			}

		});

		return panelEntregados;
	}

	// Panel productos
	public JPanel crearPanelProductos() {

		panelProductos = new JPanel();
		panelProductos.setLayout(null);
		panelProductos.setBackground(new Color(82, 27, 27));

		// Tabla
		String[] columnas = { "Nombre", "Tipo", "Precio", "Fecha" };
		modeloProductos = new DefaultTableModel(columnas, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tablaProductos = new JTable(modeloProductos) {

			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component c = super.prepareRenderer(renderer, row, column);
				if (row == hoverRow && column == hoverCol) {
					c.setBackground(new Color(176, 224, 164));
					c.setForeground(Color.black);
				} else {
					c.setBackground(new Color(58, 92, 58));
					c.setForeground(new Color(240, 240, 240));
				}
				return c;
			}
		};
		tablaProductos.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				hoverRow = tablaProductos.rowAtPoint(e.getPoint());
				hoverCol = tablaProductos.columnAtPoint(e.getPoint());
				tablaProductos.repaint();
			}
		});
		txtInfoProductos.getDocument().addDocumentListener(new DocumentListener() {
	         @Override
	         public void insertUpdate(DocumentEvent e) { guardar(); }
	
	         @Override
	         public void removeUpdate(DocumentEvent e) { guardar(); }
	
	         @Override
	         public void changedUpdate(DocumentEvent e) {}
	
	         private void guardar() {
			        if (cargandoInfo) return;

			        int fila = tablaProductos.getSelectedRow();
			        if (fila == -1) return;

			        String nombre = tablaProductos.getValueAt(fila,0).toString();
			        
			        Producto p = gestor.buscarProducto(nombre);
			        p.setInfo(txtInfoProductos.getText());
			        gestor.actualizarInfoProducto(p);
			    
			    }
	     });	 
		JScrollPane scrollInfoProductos = new JScrollPane(txtInfoProductos);
	    scrollInfoProductos.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
	    panelInfoProductos = new JPanel(new BorderLayout(5,5));
	    JLabel info = new JLabel("Detalles:");
	    info.setForeground(new Color(240,240,240));
	    panelInfoProductos.add(info, BorderLayout.NORTH);
	    panelInfoProductos.add(scrollInfoProductos, BorderLayout.CENTER);
	    panelInfoProductos.setBackground(new Color(82, 27, 27));
	    panelInfoProductos.setBounds(20,338,260,70);
	    panelInfoProductos.setVisible(false);
	    panelProductos.add(panelInfoProductos);
		tablaProductos.setRowSelectionAllowed(true);
		tablaProductos.setColumnSelectionAllowed(true);
		tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tablaProductos.setFillsViewportHeight(true);
		// Listener para filas
				tablaProductos.getSelectionModel().addListSelectionListener(e -> {
					if (!e.getValueIsAdjusting()) {
						verSeleccionado(tablaProductos);
					}
					int fila = tablaProductos.getSelectedRow();
					if(fila == -1) {
						panelInfoProductos.setVisible(false);
			        	return;
					}
					panelInfoProductos.setVisible(true);
					cargandoInfo = true;
					String nombre = tablaProductos.getValueAt(fila,0).toString();
				    String infoProducto = gestor.buscarProducto(nombre).getInfo();
				    txtInfoProductos.setText(infoProducto);
				    cargandoInfo = false;

				});
		// Listener para columnas
		tablaProductos.getColumnModel().getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				verSeleccionado(tablaProductos);
			}
		});
		DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
		centrado.setHorizontalAlignment(SwingConstants.CENTER);
		tablaProductos.getTableHeader().setBackground(new Color(255, 240, 212));
		tablaProductos.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		tablaProductos.getColumnModel().getColumn(0).setPreferredWidth(100); // Tipo
		tablaProductos.getColumnModel().getColumn(1).setPreferredWidth(55); // Tipo
		tablaProductos.getColumnModel().getColumn(2).setPreferredWidth(10); // Precio
		tablaProductos.getColumnModel().getColumn(3).setPreferredWidth(10); // Fecha
		tablaProductos.getColumnModel().getColumn(0).setCellRenderer(centrado);
		tablaProductos.getColumnModel().getColumn(1).setCellRenderer(centrado);
		tablaProductos.getColumnModel().getColumn(2).setCellRenderer(centrado);
		tablaProductos.getColumnModel().getColumn(3).setCellRenderer(centrado);

		JScrollPane scrollTablaProductos = new JScrollPane(tablaProductos);
		scrollTablaProductos.setBounds(210, 20, 340, 300);
		scrollTablaProductos.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240), 1));
		panelProductos.add(scrollTablaProductos);

		// Doble click para editar
		tablaProductos.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() != 2)
					return;
				if (tablaProductos.getSelectedRow() == -1 || tablaProductos.getSelectedColumn() <= 0)
					if (tablaProductos.getSelectedColumn() <= 0) {
						lblDetalle.setText("No se puede modificar el nombre, cree un nuevo producto");
						return;
					}
				int fila = tablaProductos.getSelectedRow();
				int col = tablaProductos.getSelectedColumn();
				JComboBox<String> cbTipo = new JComboBox<>(
						new String[] { "Menú", "Masas saladas", "Masas dulces", "Aperitivos", "Otros platos" });
				String nuevo = "";
				String valorActual = tablaProductos.getValueAt(tablaProductos.getSelectedRow(), tablaProductos.getSelectedColumn()).toString();
				String dato = tablaProductos.getModel().getColumnName(col);
				if (dato.equalsIgnoreCase("precio"))
					nuevo = (String) JOptionPane.showInputDialog(null, "Nuevo precio: ", "Modificar precio",
							JOptionPane.PLAIN_MESSAGE, null, null, valorActual);
				else if (dato.equalsIgnoreCase("fecha"))
					nuevo = (String) JOptionPane.showInputDialog(null, "Nueva fecha:", "Modificar fecha",
							JOptionPane.PLAIN_MESSAGE, null, null, valorActual);
				else if (dato.equalsIgnoreCase("tipo")) {
					cbTipo.setSelectedItem(valorActual);
					JOptionPane.showConfirmDialog(null, cbTipo, "Nuevo tipo", JOptionPane.OK_CANCEL_OPTION,
							JOptionPane.PLAIN_MESSAGE);
					nuevo = (String) cbTipo.getSelectedItem();
				}
				if (nuevo != null && !nuevo.isBlank()) {
					tablaProductos.setValueAt(nuevo, fila, col);
					// guardar cambio
					Producto p = new Producto(tablaProductos.getValueAt(fila, 0).toString(),
							tablaProductos.getValueAt(fila, 1).toString(),
							Integer.parseInt(tablaProductos.getValueAt(fila, 2).toString()),
							tablaProductos.getValueAt(fila, 3).toString());
					if (!gestor.actualizarProducto(p)) {
						lblDetalle.setText("No se pudo modificar " + tablaProductos.getValueAt(fila, 0).toString());
						actualizarProductos();
					}

				}

			}

			public void mouseExited(MouseEvent e) {
				hoverRow = -1;
				hoverCol = -1;
			}
		});

		// Botones
		JButton btnAgregar = new JButton("Agregar Producto");
		btnAgregar.setBounds(20, 20, 160, 30);
		JButton btnEliminar = new JButton("Eliminar Producto");
		btnEliminar.setBounds(20, 60, 160, 30);
		JButton btnActualizar = new JButton("Actualizar Lista");
		btnActualizar.setBounds(20, 100, 160, 30);

		for (JButton boton : new JButton[] { btnAgregar, btnEliminar, btnActualizar }) {
			boton.addMouseListener(new MouseAdapter() {
				public void mouseEntered(MouseEvent e) {
					boton.setBackground(new Color(68, 82, 57));
					boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
					boton.setBorder(BorderFactory.createLineBorder(Color.white, 2));
					boton.setForeground(new Color(240, 240, 240));
				}

				public void mouseExited(MouseEvent e) {
					boton.setBackground(new JButton().getBackground());
					boton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
					boton.setForeground(Color.black);
					boton.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
				}
			});
		}

		btnAgregar.addActionListener(e -> AgregarProducto());
		btnEliminar.addActionListener(e -> eliminarProducto());
		btnActualizar.addActionListener(e -> actualizarProductos());

		panelProductos.add(btnAgregar);
		panelProductos.add(btnEliminar);
		panelProductos.add(btnActualizar);

		// Filtro
		JLabel lblFiltrar = new JLabel("Buscar por:");
		lblFiltrar.setForeground(Color.WHITE);
		lblFiltrar.setBounds(20, 150, 70, 25);
		panelProductos.add(lblFiltrar);

		JComboBox<String> tipoFiltro = new JComboBox<>(new String[] { "Nombre", "Tipo", "Precio", "Fecha" });
		tipoFiltro.setBounds(90, 150, 90, 25);
		panelProductos.add(tipoFiltro);

		JTextField txtFiltro = new JTextField();
		txtFiltro.setBounds(20, 180, 160, 25);
		panelProductos.add(txtFiltro);

		sorterProductos = new TableRowSorter<>(modeloProductos);
		tablaProductos.setRowSorter(sorterProductos);

		txtFiltro.getDocument().addDocumentListener(new DocumentListener() {

			public void insertUpdate(DocumentEvent e) {
				filtrar();
			}

			public void removeUpdate(DocumentEvent e) {
				filtrar();
			}

			public void changedUpdate(DocumentEvent e) {
				filtrar();
			}

			private void filtrar() {
				String texto = txtFiltro.getText();

				int col = tipoFiltro.getSelectedIndex();
				if (col >= 0)
					sorterProductos.setRowFilter(RowFilter.regexFilter("(?i)" + texto, col));
			}
		});

		return panelProductos;
	}
	// Mostrar panel de productos
	private void mostrarPanelProductos() {
		setTitle("Lo de Yaque - Agenda de productos");
		limpiarCampos(panelPedidos);
		limpiarCampos(panelEntregados);
		panelPrincipal.removeAll();
		panelProductos.setBounds(180, 0, 610, 450); // ocupar todo panelPrincipal
		inicializar();
		panelProductos.add(lblDetalle);
		panelPrincipal.add(panelProductos, BorderLayout.CENTER); // agregar al panelPrincipal
		panelPrincipal.revalidate();
		panelPrincipal.repaint();
		actualizarProductos();
	}

	// Actualizar productos
	private void actualizarProductos() {
		tablaProductos.setRowSorter(null);
	    tablaProductos.clearSelection();

	    modeloProductos.setRowCount(0);   

	    for (Producto p : gestor.obtenerProductos()) {   
	        modeloProductos.addRow(new Object[] {
	            p.getNombre(),
	            p.getTipo(),
	            p.getPrecio(),
	            p.getFecha()
	        });
	    }
	    sorterProductos.modelStructureChanged();
	    tablaProductos.setRowSorter(sorterProductos); 
	}


	// Mostrar panel de vendidos
	private void mostrarPanelPedidos() {
		setTitle("Lo de Yaque - Agenda de pedidos");
		limpiarCampos(panelProductos);
		limpiarCampos(panelEntregados);
		panelPrincipal.removeAll();
		panelPedidos.setBounds(180, 0, 610, 450); // ocupar todo panelPrincipal
		inicializar();
		panelPedidos.add(lblDetalle);
		panelPrincipal.add(panelPedidos, BorderLayout.CENTER); // agregar al panelPrincipal
		panelPrincipal.revalidate();
		panelPrincipal.repaint();
		actualizarPedidos();
	}

	private void actualizarPedidos() {
		tablaPedidos.clearSelection();
	    tablaPedidos.setRowSorter(null);

	    modeloPedidos.setRowCount(0);

	    for (Pedido p : gestor.obtenerPedidos()) {
	        modeloPedidos.addRow(new Object[] {
	            p.getId(),
	            p.getNombre(),
	            p.getPrecio(),
	            p.getFecha(),
	            p.getModalidad(),
	            p.getNombreCliente()
	        });
	    }
	    sorterPedidos.modelStructureChanged();
	    tablaPedidos.setRowSorter(sorterPedidos); 
	}


	// Mostrar panel de entregados
	private void mostrarPanelEntregados() {
		setTitle("Lo de Yaque - Pedidos entregados");
		limpiarCampos(panelProductos);
		limpiarCampos(panelPedidos);
		panelPrincipal.removeAll();
		panelEntregados.setBounds(180, 0, 610, 450); // ocupar todo panelPrincipal
		inicializar();
		panelEntregados.add(lblDetalle);
		panelPrincipal.add(panelEntregados, BorderLayout.CENTER); // agregar al panelPrincipal
		panelPrincipal.revalidate();
		panelPrincipal.repaint();
		actualizarEntregados();
	}

	// Actualizar tabla de pedidos
	private void actualizarEntregados() {
		tablaEntregados.clearSelection();
	    tablaEntregados.setRowSorter(null);

	    modeloEntregados.setRowCount(0);

	    for (Pedido p : gestor.obtenerEntregados()) {
	        modeloEntregados.addRow(new Object[] {
	            p.getId(),
	            p.getNombre(),
	            p.getPrecio(),
	            p.getFecha(),
	            p.getModalidad(),
	            p.getNombreCliente()
	        });
	    }
	    sorterEntregados.modelStructureChanged();
	    tablaEntregados.setRowSorter(sorterEntregados); 
	}


	// Eliminar producto
	private void eliminarProducto() {
		int fila = tablaProductos.getSelectedRow();
		if (fila == -1) {
			lblDetalle.setText("Ningun producto seleccionado");
			return;
		}
		String nombre = tablaProductos.getValueAt(fila, 0).toString();
		String precio = tablaProductos.getValueAt(fila, 2).toString();
		int confirmar = JOptionPane.showConfirmDialog(this, "¿Eliminar producto " + nombre + "?", "Confirmar",
				JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (confirmar == JOptionPane.YES_OPTION) {

			if (gestor.eliminarProducto(nombre)) {
				lblDetalle.setText("Producto " + nombre + " (" + precio + "$)" + " eliminado.");

			} else {
				lblDetalle.setText("No se pudo eliminar el producto: " + nombre);
			}
		}
		actualizarProductos();
	}

	private void eliminarEntregado() {
		int fila = tablaEntregados.getSelectedRow();
		if (fila == -1) {
			lblDetalle.setText("Seleccione un pedido entregado");
			return;
		}
		int id = Integer.parseInt(tablaEntregados.getValueAt(fila, 0).toString());
		String pedido = (String) tablaEntregados.getValueAt(fila, 1);
		String cliente = (String) tablaEntregados.getValueAt(fila, 5);
		int confirmar = JOptionPane.showConfirmDialog(this, "¿Eliminar pedido entregado: " + pedido + "?", "Confirmar",
				JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (confirmar == JOptionPane.YES_OPTION) {

			if (gestor.eliminarEntregado(id)) {
				lblDetalle.setText("Pedido (entregado) de " + pedido + " para " + cliente + " eliminado.");

			} else {
				lblDetalle.setText("No se pudo eliminar el pedido (entregado) de " + pedido + " para " + cliente);
			}
		}
		actualizarEntregados();
	}

	// Agregar producto
	private void AgregarProducto() {
		JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
		JTextField txtNombre = new JTextField();
		JTextField txtPrecio = new JTextField();
		JTextField txtFecha = new JTextField();
		JComboBox<String> cbTipo = new JComboBox<>(
				new String[] { "Menú", "Masas saladas", "Masas dulces", "Aperitivos", "Otros platos" });
		form.add(new JLabel("Nombre:"));
		form.add(txtNombre);
		form.add(new JLabel("Tipo:"));
		form.add(cbTipo);
		form.add(new JLabel("Precio:"));
		form.add(txtPrecio);
		form.add(new JLabel("Fecha:"));
		form.add(txtFecha);
		boolean exito = false;
		do {
			int opcion = JOptionPane.showConfirmDialog(this, form, "Nuevo Producto", JOptionPane.OK_CANCEL_OPTION,
					JOptionPane.PLAIN_MESSAGE);
			if (!gestor.existeProducto(txtNombre.getText())) {
				if (!txtNombre.getText().isBlank() && !txtPrecio.getText().isBlank() && !txtFecha.getText().isBlank()) {
					if (opcion == JOptionPane.OK_OPTION) {
						String nombre = txtNombre.getText();
						if (gestor.buscarProducto(nombre) == null) {
							int precio = 0;
							try {
								precio = Integer.parseInt(txtPrecio.getText());
							} catch (Exception e) {
								lblDetalle.setText("El precio es inválido");
								return;
							}
							;
							String fecha = txtFecha.getText();
							String tipo = cbTipo.getSelectedItem().toString();
							exito = gestor.agregarProducto(nombre, tipo, precio, fecha);
							if (exito) {
								lblDetalle.setText(nombre + " (" + precio + "$)" + " agregado");
								actualizarProductos();
							} else
								lblDetalle.setText("No se pudo agregar el producto " + nombre);
	
						} else {
							lblDetalle.setText(
									nombre + "(" + gestor.buscarProducto(nombre).getPrecio() + "$)" + " ya está agregado");
							exito = true;
						}
					} else
						exito = true;
				} else {
					exito = true;
					lblDetalle.setText("No se pudo agregar el producto");
				}
			}else {
				lblDetalle.setText("Ya existe el producto: "+txtNombre.getText());
				exito = true;
			}
		} while (!exito);
	}
	// Ver celda seleccionada en una tabla
	private void verSeleccionado(JTable tabla) {

		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			return;
		}

		int col = tabla.getSelectedColumn();
		if (col == -1) {
			return;
		}
		String valor = (tabla.getValueAt(fila, col).toString());
		lblDetalle.setText(valor);
	}
	
	// Establecer un pedido como entregado
	private void entregar() {

		if (tablaPedidos.getSelectedRow() == -1) {
			lblDetalle.setText("Ningun pedido seleccionado");
			return;
		}
		int fila = tablaPedidos.getSelectedRow();
		int id = Integer.parseInt(tablaPedidos.getValueAt(fila, 0).toString());

		Pedido p = gestor.buscarPedido(id);

		if (p == null) {
			lblDetalle.setText("Ningun pedido seleccionado");
			return;
		}

		// Confirmación
		int opcion = JOptionPane.showConfirmDialog(this, "¿Marcar este pedido como entregado?\n" + "Pedido: "
				+ p.getNombre() + "\n" + "Cliente: " + p.getNombreCliente(), "Confirmar", JOptionPane.YES_NO_OPTION);

		if (opcion != JOptionPane.YES_OPTION) {
			return;
		}

		// Intentar mover el pedido a la tabla entregados

		if (!gestor.marcarEntregado(p)) {
			lblDetalle.setText("No se ha podido marcar el pedido " + p.getId() + "como entregado");
			return;
		}

		// Actualizar tablas
		actualizarPedidos();
		actualizarEntregados();

		lblDetalle.setText("Pedido de " + p.getNombre() + " entregado a " + p.getNombreCliente() + " correctamente");
	}

	// Eliminar pedido
	private void eliminarPedido() {
		int fila = tablaPedidos.getSelectedRow();
		if (fila == -1) {
			lblDetalle.setText("Seleccioná un pedido.");
			return;
		}
		int id = Integer.parseInt( tablaPedidos.getValueAt(fila, 0).toString());
		int confirmar = JOptionPane.showConfirmDialog(this, "¿Eliminar pedido " + id + "?", "Confirmar",
				JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (confirmar == JOptionPane.YES_OPTION) {

			if (gestor.eliminarPedido(id)) {
				lblDetalle.setText("Pedido " + id + "eliminado.");

			} else {
				lblDetalle.setText("No se pudo eliminar el pedido " + id);
			}
		}
		actualizarPedidos();
	}

	// Agregar pedido
	private void AgregarPedido() {
		boolean exito = false;
		JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
		JTextField txtPedido = new JTextField();
		JTextField txtFecha = new JTextField();
		JTextField txtPrecio = new JTextField();
		JComboBox<String> cbTipo = new JComboBox<>(new String[] { "Delivery", "Retiro" });
		JTextField txtCliente = new JTextField();

		form.add(new JLabel("Pedido:"));
		form.add(txtPedido);
		form.add(new JLabel("Precio:"));
		form.add(txtPrecio);
		form.add(new JLabel("Fecha de entrega:"));
		form.add(txtFecha);
		form.add(new JLabel("Modalidad:"));
		form.add(cbTipo);
		form.add(new JLabel("Nombre del cliente:"));
		form.add(txtCliente);

		do {
			int opcion = JOptionPane.showConfirmDialog(this, form, "Nuevo Pedido", JOptionPane.OK_CANCEL_OPTION,
					JOptionPane.PLAIN_MESSAGE);
			if (!txtPedido.getText().isBlank() && !txtPrecio.getText().isBlank() && !txtFecha.getText().isBlank()
					&& !txtCliente.getText().isBlank()) {
				if (opcion == JOptionPane.OK_OPTION) {
					String pedido = txtPedido.getText();
					int precio = 0;
					try {
						precio = Integer.parseInt(txtPrecio.getText());
					} catch (Exception e) {
						lblDetalle.setText("El precio es inválido");
						return;
					}
					;
					String fecha = txtFecha.getText();
					String tipo = cbTipo.getSelectedItem().toString();
					String cliente = txtCliente.getText();
					exito = gestor.agregarPedido(pedido, precio, fecha, tipo, cliente);
					if (exito) {
						lblDetalle.setText("Pedido de " + pedido + " para " + cliente + " agregado");
						actualizarPedidos();
					} else
						lblDetalle.setText("No se pudo agregar el pedido.");

				}
			} else {
				exito = true;
				lblDetalle.setText("No se pudo agregar el pedido.");
			}
		} while (!exito);
	}
	
	public void inicializar() {
		KeyboardFocusManager.getCurrentKeyboardFocusManager().clearGlobalFocusOwner();

		tablaPedidos.clearSelection();
		tablaProductos.clearSelection();
		tablaEntregados.clearSelection();

	}

	private void limpiarCampos(JPanel panel) {
		for (Component c : panel.getComponents()) {
			if (c instanceof JTextField) {
				((JTextField) c).setText("");
			}
			if (c instanceof JComboBox) {
				((JComboBox<?>) c).setSelectedIndex(0);
			}
		}
		tablaPedidos.clearSelection();
		tablaEntregados.clearSelection();
		tablaProductos.clearSelection();

	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new GUI());

	}
}
