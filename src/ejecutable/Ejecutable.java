package ejecutable;

import vista.VentanaProducto;
import controlador.ControladorProducto;
import javax.swing.SwingUtilities;
import controlador.*;

public class Ejecutable {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				VentanaProducto ventana = new VentanaProducto();
				new ControladorProducto(ventana);
				ventana.setVisible(true);
			}
		});
	}
}