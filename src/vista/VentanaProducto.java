package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaProducto extends JFrame {
	public JTextField txtBuscar;
	public JButton btnBuscar, btnAgregarInicio, btnAgregarFinal, btnEditar, btnEliminar, btnEliminarTodo, btnRefrescar;
	public JTable tabla;
	public DefaultTableModel modelo;

	public VentanaProducto() {
		setTitle("MiniMarket - Sistema de Productos");
		setSize(880, 520);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		getContentPane().setBackground(new Color(245, 247, 250));

		JLabel titulo = new JLabel("MiniMarket - Sistema de Productos", SwingConstants.CENTER);
		titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
		titulo.setPreferredSize(new Dimension(100, 50));
		add(titulo, BorderLayout.NORTH);

		JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
		panelTop.setBackground(new Color(235, 242, 249));
		panelTop.add(new JLabel("Buscar por código:"));
		txtBuscar = new JTextField(12);
		panelTop.add(txtBuscar);
		btnBuscar = new JButton("Buscar");
		panelTop.add(btnBuscar);
		btnRefrescar = new JButton("Refrescar");
		panelTop.add(btnRefrescar);
		add(panelTop, BorderLayout.PAGE_START);

		modelo = new DefaultTableModel(new Object[] { "Código", "Nombre", "Precio", "Cantidad", "Categoría" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tabla = new JTable(modelo);
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setRowHeight(26);
		tabla.getTableHeader().setReorderingAllowed(false);
		JScrollPane scroll = new JScrollPane(tabla);
		add(scroll, BorderLayout.CENTER);

		JPanel panelBot = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
		panelBot.setBackground(new Color(235, 242, 249));

		btnAgregarInicio = new JButton("Agregar al inicio");
		btnAgregarFinal = new JButton("Agregar al final");
		btnEditar = new JButton("Editar");
		btnEliminar = new JButton("Eliminar");
		btnEliminarTodo = new JButton("Eliminar todo");

		JButton[] bs = { btnAgregarInicio, btnAgregarFinal, btnEditar, btnEliminar, btnEliminarTodo };
		for (JButton b : bs) {
			b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
			b.setBackground(new Color(70, 130, 180));
			b.setForeground(Color.WHITE);
			b.setFocusPainted(false);
			panelBot.add(b);
		}

		add(panelBot, BorderLayout.SOUTH);
	}
}