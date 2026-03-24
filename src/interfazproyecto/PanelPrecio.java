package interfazproyecto;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author javier-arl
 */
public class PanelPrecio extends JPanel {

	private JLabel precioBoleto = new JLabel("Precio del boleto de primera clase: ");
	private JTextField precio = new JTextField(20);

	public PanelPrecio() {

		Color fondo = new Color(175, 235, 255);
		this.setBackground(fondo);

		add(precioBoleto);
		add(precio);

	}

	/**
	 * @return the precio
	 */
	public JTextField getPrecio() {
		return precio;
	}

}
