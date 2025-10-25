package controlador;

import modelo.*;
import vista.*;
import javax.swing.*;
import java.awt.event.*;

public class ControladorProducto implements ActionListener {
	private Lista lista;
	private VentanaProducto vista;

	public ControladorProducto(VentanaProducto vista) {
		this.vista = vista;
		lista = new Lista();

		vista.btnAgregarInicio.addActionListener(this);
		vista.btnAgregarFinal.addActionListener(this);
		vista.btnEditar.addActionListener(this);
		vista.btnEliminar.addActionListener(this);
		vista.btnEliminarTodo.addActionListener(this);
		vista.btnBuscar.addActionListener(this);
		vista.btnRefrescar.addActionListener(this);

		cargarEjemplo();
		refrescarTablaDesdeLista();
		return;
	}

	private void cargarEjemplo() {
		lista.insertarFinal(new Producto("2020", "Cloro", 2.0, 10, "Limpieza"));
		lista.insertarFinal(new Producto("1001", "Jabón", 3.5, 15, "Limpieza"));
		lista.insertarFinal(new Producto("3002", "Coca Cola", 1.5, 20, "Bebidas"));
		return;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object src = e.getSource();

		if (src == vista.btnAgregarInicio)
			abrirDialogAgregar(true);
		else if (src == vista.btnAgregarFinal)
			abrirDialogAgregar(false);
		else if (src == vista.btnEditar)
			abrirDialogEditar();
		else if (src == vista.btnEliminar)
			eliminarSeleccionado();
		else if (src == vista.btnEliminarTodo)
			eliminarTodo();
		else if (src == vista.btnBuscar)
			buscarPorCodigo();
		else if (src == vista.btnRefrescar)
			refrescarTablaDesdeLista();
		return;
	}

	private void abrirDialogAgregar(boolean alInicio) {
		JTextField txtCodigo = new JTextField();
		JTextField txtNombre = new JTextField();
		JTextField txtPrecio = new JTextField();
		JTextField txtCantidad = new JTextField();
		JComboBox<String> cmbCategoria = new JComboBox<>(new String[] { "Bebidas", "Tienda", "Limpieza" });

		Object[] campos = { "Código (4 dígitos):", txtCodigo, "Nombre (solo letras):", txtNombre, "Precio (>0):",
				txtPrecio, "Cantidad (entero >0):", txtCantidad, "Categoría:", cmbCategoria };

		int opcion = JOptionPane.showConfirmDialog(null, campos, alInicio ? "Agregar al inicio" : "Agregar al final",
				JOptionPane.OK_CANCEL_OPTION);

		if (opcion != JOptionPane.OK_OPTION)
			return;

		String codigo = txtCodigo.getText().trim();
		String nombre = txtNombre.getText().trim();
		String precioTxt = txtPrecio.getText().trim();
		String cantidadTxt = txtCantidad.getText().trim();
		String categoria = cmbCategoria.getSelectedItem().toString();

		String err = validarCampos(codigo, nombre, precioTxt, cantidadTxt);
		if (!err.isEmpty()) {
			JOptionPane.showMessageDialog(null, err);
			return;
		}

		double precio = Double.parseDouble(precioTxt);
		int cantidad = Integer.parseInt(cantidadTxt);
		Producto p = new Producto(codigo, nombre, precio, cantidad, categoria);
		String msg = alInicio ? lista.insertarInicio(p) : lista.insertarFinal(p);

		JOptionPane.showMessageDialog(null, msg);
		refrescarTablaDesdeLista();
		return;
	}

	private void eliminarSeleccionado() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione una fila para eliminar");
			return;
		}

		String codigo = vista.modelo.getValueAt(fila, 0).toString();
		int op = JOptionPane.showConfirmDialog(null, "¿Confirma eliminar el producto?", "Eliminar",
				JOptionPane.YES_NO_OPTION);
		if (op != JOptionPane.YES_OPTION)
			return;

		String msg = lista.eliminar(codigo);
		JOptionPane.showMessageDialog(null, msg);
		refrescarTablaDesdeLista();
		return;
	}

	private void eliminarTodo() {
		int op = JOptionPane.showConfirmDialog(null, "¿Desea eliminar TODOS los productos?", "Confirmar",
				JOptionPane.YES_NO_OPTION);
		if (op != JOptionPane.YES_OPTION)
			return;

		lista.vaciar();
		JOptionPane.showMessageDialog(null, "Todos los productos fueron eliminados");
		refrescarTablaDesdeLista();
		return;
	}

	private void buscarPorCodigo() {
		String codigo = vista.txtBuscar.getText().trim();
		if (codigo.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Ingrese un código para buscar");
			return;
		}

		Producto encontrado = lista.buscar(codigo);
		if (encontrado == null) {
			JOptionPane.showMessageDialog(null, "Producto no encontrado");
			return;
		}

		vista.modelo.setRowCount(0);
		vista.modelo.addRow(new Object[] { encontrado.getCodigo(), encontrado.getNombre(), encontrado.getPrecio(),
				encontrado.getCantidad(), encontrado.getCategoria() });
		return;
	}

	private void refrescarTablaDesdeLista() {
		vista.modelo.setRowCount(0);
		Nodo aux = lista.getCabeza();
		while (aux != null) {
			Producto p = aux.getProducto();
			vista.modelo.addRow(
					new Object[] { p.getCodigo(), p.getNombre(), p.getPrecio(), p.getCantidad(), p.getCategoria() });
			aux = aux.getSiguiente();
		}
		return;
	}

	private String validarCampos(String codigo, String nombre, String precioTxt, String cantidadTxt) {
		if (!codigo.matches("\\d{4}"))
			return "El código debe tener 4 números";
		if (!nombre.matches("[a-zA-Z ]+"))
			return "El nombre solo debe tener letras";
		try {
			double precio = Double.parseDouble(precioTxt);
			if (precio <= 0)
				return "El precio debe ser mayor a 0";
		} catch (Exception e) {
			return "Precio inválido";
		}
		try {
			int cantidad = Integer.parseInt(cantidadTxt);
			if (cantidad <= 0)
				return "La cantidad debe ser mayor a 0";
		} catch (Exception e) {
			return "Cantidad inválida";
		}
		return "";
	}

	// --- editar producto ---
	private void abrirDialogEditar() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione una fila para editar");
			return;
		}

		String codigo = vista.modelo.getValueAt(fila, 0).toString();
		Producto p = lista.buscar(codigo);
		if (p == null) {
			JOptionPane.showMessageDialog(null, "Producto no encontrado en la lista");
			return;
		}

		// campos con los valores actuales
		JTextField txtNombre = new JTextField(p.getNombre());
		JTextField txtPrecio = new JTextField(String.valueOf(p.getPrecio()));
		JTextField txtCantidad = new JTextField(String.valueOf(p.getCantidad()));
		JComboBox<String> cmbCategoria = new JComboBox<>(new String[] { "Bebidas", "Tienda", "Limpieza" });
		cmbCategoria.setSelectedItem(p.getCategoria());

		Object[] campos = { "Código:", new JLabel(p.getCodigo()), "Nombre (solo letras):", txtNombre, "Precio (>0):",
				txtPrecio, "Cantidad (entero >0):", txtCantidad, "Categoría:", cmbCategoria };

		int opcion = JOptionPane.showConfirmDialog(null, campos, "Editar producto", JOptionPane.OK_CANCEL_OPTION);
		if (opcion != JOptionPane.OK_OPTION)
			return;

		String nombreN = txtNombre.getText().trim();
		String precioTxt = txtPrecio.getText().trim();
		String cantidadTxt = txtCantidad.getText().trim();
		String categoriaN = cmbCategoria.getSelectedItem().toString();

		String err = validarCampos(p.getCodigo(), nombreN, precioTxt, cantidadTxt);
		if (!err.isEmpty()) {
			JOptionPane.showMessageDialog(null, err);
			return;
		}

		double precioN = Double.parseDouble(precioTxt);
		int cantidadN = Integer.parseInt(cantidadTxt);

		// actualizar el objeto existente
		p.setNombre(nombreN);
		p.setPrecio(precioN);
		p.setCantidad(cantidadN);
		p.setCategoria(categoriaN);

		JOptionPane.showMessageDialog(null, "Producto actualizado");
		refrescarTablaDesdeLista();
		return;
	}

}