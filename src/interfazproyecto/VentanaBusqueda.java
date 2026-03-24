package interfazproyecto;

import Codigo.*;
import exceptions.BoletoNoEncontrado;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author javier-arl
 */
public class VentanaBusqueda extends JFrame {

	private ArrayList<Boleto> boletos;
	private PanelBusquedaSup panelArriba;
	private Toolkit miSistema;
	private Image icon;
	private PanelBoton cancelar;

	public VentanaBusqueda(ArrayList<Boleto> lista) {
		boletos = lista;
		this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
		this.setBoletos(lista);
		setTitle("Busqueda");
		setSize(950, 150);
		setLocationRelativeTo(null);
		setResizable(false);

		miSistema = Toolkit.getDefaultToolkit();
		icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		EventoBoton eboton = new EventoBoton();
		panelArriba = new PanelBusquedaSup();
		cancelar = new PanelBoton();

		EventoCerrar cerrar = new EventoCerrar();

		panelArriba.getAceptar1().addActionListener(eboton);
		panelArriba.getAceptar2().addActionListener(eboton);
		add(panelArriba);

		cancelar.getCancelar().addActionListener(cerrar);
		this.add(cancelar);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);

	}

	class EventoBoton implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			Sistema sistema = new Sistema();
			Boleto bol;
			int i;
			if (e.getActionCommand().compareToIgnoreCase("Buscar por nombre") == 0) {
				try {
					bol = sistema.buscarBoletoNombre(boletos, panelArriba.getNombretxt().getText());
					if (bol.getInformacionVuelo() instanceof Nacional) {
						VentanaResultadoBusquedaNacional nac = new VentanaResultadoBusquedaNacional(bol);
					} else {
						VentanaResultadoBusquedaInternacional inter = new VentanaResultadoBusquedaInternacional(bol);
					}
				} catch (BoletoNoEncontrado ex) {
					JOptionPane.showMessageDialog(null, "Error al encontrar boleto", "Boleto no encontrado", JOptionPane.ERROR_MESSAGE);
				}
			}
			if (e.getActionCommand().compareToIgnoreCase("Buscar por folio") == 0) {
				try {
					bol = sistema.buscarBoletoFolio(boletos, Integer.parseInt(panelArriba.getFoliotxt().getText()));
					if (bol.getInformacionVuelo() instanceof Nacional) {
						VentanaResultadoBusquedaNacional nac = new VentanaResultadoBusquedaNacional(bol);
					} else {
						VentanaResultadoBusquedaInternacional inter = new VentanaResultadoBusquedaInternacional(bol);
					}
				} catch (BoletoNoEncontrado ex) {
					JOptionPane.showMessageDialog(null, "Error al encontrar boleto", "Boleto no encontrado", JOptionPane.ERROR_MESSAGE);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Por favor, revise los campos ingresados\n" + ex.getLocalizedMessage(), "Campo incorrecto", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	class EventoCerrar implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			dispose();
		}

	}

	/**
	 * @return the boletos
	 */
	public ArrayList<Boleto> getBoletos() {
		return boletos;
	}

	/**
	 * @param boletos the boletos to set
	 */
	public void setBoletos(ArrayList<Boleto> boletos) {
		this.boletos = boletos;
	}

}
