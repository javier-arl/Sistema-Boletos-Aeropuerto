package interfazproyecto;

import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelEliminar extends JFrame {

	public PanelEliminar() {
		JLabel nombre = new JLabel("Nombre:");
		JLabel folio = new JLabel("Folio:");
		JTextField nombretxt = new JTextField(20);
		JTextField foliotxt = new JTextField(20);
		JButton aceptar1 = new JButton("Eliminar");
		JButton aceptar2 = new JButton("Eliminar");

		this.add(nombre);
		this.add(nombretxt);
		this.add(aceptar1);

		this.add(folio);
		this.add(foliotxt);
		this.add(aceptar2);
	}

}
