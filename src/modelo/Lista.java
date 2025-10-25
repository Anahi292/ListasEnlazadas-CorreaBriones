package modelo;

public class Lista {
	private Nodo cabeza;

	public Lista() {
		cabeza = null;
	}

	public boolean estaVacia() {
		return cabeza == null;
	}

	public String insertarInicio(Producto p) {
		Nodo nuevo = new Nodo(p);
		nuevo.setSiguiente(cabeza);
		cabeza = nuevo;
		return "Producto insertado al inicio";
	}

	public String insertarFinal(Producto p) {
		String mensaje = "";
		Nodo nuevo = new Nodo(p);
		if (estaVacia()) {
			cabeza = nuevo;
			mensaje = "Producto insertado al final";
		} else {
			Nodo aux = cabeza;
			while (aux.getSiguiente() != null) {
				aux = aux.getSiguiente();
			}
			aux.setSiguiente(nuevo);
			mensaje = "Producto insertado al final";
		}
		return mensaje;
	}

	public String eliminar(String codigo) {
		String mensaje = "";
		if (estaVacia()) {
			mensaje = "Lista vacia";
		} else if (cabeza.getProducto().getCodigo().equals(codigo)) {
			cabeza = cabeza.getSiguiente();
			mensaje = "Producto eliminado";
		} else {
			Nodo actual = cabeza;
			while (actual.getSiguiente() != null && !actual.getSiguiente().getProducto().getCodigo().equals(codigo)) {
				actual = actual.getSiguiente();
			}
			if (actual.getSiguiente() == null) {
				mensaje = "No encontrado";
			} else {
				actual.setSiguiente(actual.getSiguiente().getSiguiente());
				mensaje = "Producto eliminado";
			}
		}
		return mensaje;
	}

	public Producto buscar(String codigo) {
		Nodo aux = cabeza;
		while (aux != null) {
			if (aux.getProducto().getCodigo().equals(codigo)) {
				return aux.getProducto();
			}
			aux = aux.getSiguiente();
		}
		return null;
	}

	public Nodo getCabeza() {
		return cabeza;
	}
	
	public void vaciar() {
	    cabeza = null;
	    return;
	}
}
