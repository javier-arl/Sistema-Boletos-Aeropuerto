package interfazproyecto;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelImagen extends JPanel {

	private BufferedImage image;
	private Color fondo;

	public PanelImagen() {

		fondo = new Color(175, 235, 255);
		this.setBackground(fondo);

		try {
			image = ImageIO.read(new File("src/interfazproyecto/fondo.png"));
		} catch (IOException ex) {
			add(new JLabel("Error al cargar la imagen"));
		}

	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(image, 31, 62, this); // see javadoc for more info on the parameters   
	}

}
