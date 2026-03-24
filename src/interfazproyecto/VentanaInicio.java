package interfazproyecto;

import Codigo.*;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class VentanaInicio extends JFrame {

	private ArrayList<Boleto> boletos;
	private Sistema sistema;
	private Toolkit miSistema;
	private Image icon;
	private PanelBotones panelIzquierda;
	private PanelImagen panelDerecha;

	public VentanaInicio(ArrayList<Boleto> lista) {
		sistema = new Sistema();
		boletos = lista;
		setTitle("Inicio");
		setSize(850, 450);
		setLocationRelativeTo(null);
		setResizable(false);

		miSistema = Toolkit.getDefaultToolkit();
		icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		EventoCerrar eventoCerrar = new EventoCerrar();

		panelIzquierda = new PanelBotones(eventoCerrar, boletos);
		panelDerecha = new PanelImagen();
		this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.X_AXIS));
		add(panelIzquierda);
		add(panelDerecha);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}

	class EventoCerrar implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			sistema.guardarFolio();
			dispose();
		}

	}

}
