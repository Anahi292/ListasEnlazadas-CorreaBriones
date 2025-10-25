package modelo;

public class Producto {
	private String codigo;
	private String nombre;
	private double precio;
	private int cantidad;
	private String categoria;

	public Producto(String codigo, String nombre, double precio, int cantidad, String categoria) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
		this.cantidad = cantidad;
		this.categoria = categoria;
		return;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public int getCantidad() {
		return cantidad;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
		return;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
		return;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
		return;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
		return;
	}
}
