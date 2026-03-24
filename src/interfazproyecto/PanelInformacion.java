package interfazproyecto;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author javier-arl
 */
public class PanelInformacion extends JPanel {

	JLabel info = new JLabel();

	public PanelInformacion(String info) {

		Color fondo = new Color(175, 235, 255);
		this.setBackground(fondo);

		this.info.setText(info);
		add(this.info);
	}

}
