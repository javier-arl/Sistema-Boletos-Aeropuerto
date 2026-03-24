package interfazproyecto;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author javier-arl
 */
public class VentanaCancelaBoleto extends JFrame {

	public VentanaCancelaBoleto() {
		setTitle("Busqueda");
		setSize(850, 150);
		setLocationRelativeTo(null);
		setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
		setResizable(false);
		PanelBoton cancelar = new PanelBoton();

		Toolkit miSistema = Toolkit.getDefaultToolkit();
		Image icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		PanelBusquedaSup panelArriba = new PanelBusquedaSup();
		add(panelArriba);

		add(cancelar);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);

	}
}
