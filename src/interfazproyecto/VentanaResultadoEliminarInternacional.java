package interfazproyecto;

import java.awt.*;
import javax.swing.*;
import Codigo.*;
import exceptions.BoletoNoEncontrado;
import exceptions.NoSePuedeBorrarArchivo;
import java.awt.event.*;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
// * @author javier-arl
 */
public class VentanaResultadoEliminarInternacional extends VentanaFormularioInternacional {

	private PanelEliminaInternacional resultado = new PanelEliminaInternacional();
	private Boleto bol;

	public VentanaResultadoEliminarInternacional(Boleto bol, ArrayList<Boleto> list) {
		this.bol = bol;
		this.boletos = list;
		this.info = new PanelInformacion("Resultado de búsqueda");
		setTitle("Eliminar");
		setSize(500, 550);
		setLocationRelativeTo(null);
		setResizable(false);
		this.bol = bol;

		this.contenedor = new Container();
		this.barraNav = new JScrollPane();
		barraNav.setBounds(5, 10, 860, 750);

		this.miSistema = Toolkit.getDefaultToolkit();
		this.icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
		contenedor.add(info);
		contenedor.add(resultado);

		barraNav.setViewportView(contenedor);
		add(barraNav);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);

		EventoCerrar cerrar = new EventoCerrar();
		EventoEliminar elimina = new EventoEliminar();

		Internacional vuelo = (Internacional) bol.getInformacionVuelo();

		resultado.getFolio().setText(Integer.toString(bol.getFolio()));
		resultado.getFolio().setEditable(false);

		resultado.getClase().setText(bol.getInformacionPasajero().getClass().getSimpleName());
		resultado.getClase().setEditable(false);

		resultado.getPrecioVuelo().setText(Float.toString(bol.getCosto()));
		resultado.getPrecioVuelo().setEditable(false);

		resultado.getPrecioE().setText(Float.toString(bol.getInformacionPasajero().getEquipaje().getCostoEquipaje()));
		resultado.getPrecioE().setEditable(false);

		if (bol.getInformacionPasajero() instanceof PrimeraClase) {
			resultado.getMaleta1().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[0].getPeso()));
			resultado.getMaleta1().setEditable(false);

			resultado.getMaleta2().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[1].getPeso()));
			resultado.getMaleta2().setEditable(false);

			resultado.getMaleta3().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[2].getPeso()));
			resultado.getMaleta3().setEditable(false);
		} else {
			if (bol.getInformacionPasajero() instanceof Ejecutiva) {
				resultado.getMaleta1().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[0].getPeso()));
				resultado.getMaleta1().setEditable(false);

				resultado.getMaleta2().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[1].getPeso()));
				resultado.getMaleta2().setEditable(false);

				resultado.getMaleta3().setVisible(false);
			} else {
				resultado.getMaleta1().setText(Integer.toString(bol.getInformacionPasajero().getEquipaje().getMaletas()[0].getPeso()));
				resultado.getMaleta1().setEditable(false);

				resultado.getMaleta2().setVisible(false);

				resultado.getMaleta3().setVisible(false);

			}
		}

		resultado.getNumVisa().setText(Integer.toString(vuelo.getNumeroVuelo()));
		resultado.getNumVisa().setEditable(false);

		resultado.getTipoVisaT().setText(vuelo.getVisa().getClass().getSimpleName());
		resultado.getTipoVisaT().setEditable(false);

		resultado.getVigencia().setText(vuelo.getVisa().getVigencia().toString());
		resultado.getVigencia().setEditable(false);

		resultado.getNombre().setText(bol.getInformacionPasajero().getNombre());
		resultado.getNombre().setEditable(false);

		resultado.getEdad().setText(Integer.toString(bol.getInformacionPasajero().getEdad()));
		resultado.getEdad().setEditable(false);

		resultado.getGenero().setText(Character.toString(bol.getInformacionPasajero().getGenero()));
		resultado.getGenero().setEditable(false);

		resultado.getNumVuelo().setText(Integer.toString(vuelo.getNumeroVuelo()));
		resultado.getNumVuelo().setEditable(false);

		resultado.getAerolinea().setText(vuelo.getAerolinea());
		resultado.getAerolinea().setEditable(false);

		resultado.getDestino().setText(vuelo.getDestino());
		resultado.getDestino().setEditable(false);

		resultado.getAsiento().setText(Integer.toString(bol.getNumeroAsiento()));
		resultado.getAsiento().setEditable(false);

		resultado.getRegresar().addActionListener(cerrar);
		resultado.getEliminar().addActionListener(elimina);

	}

	class EventoCerrar implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			dispose();
		}

	}

	class EventoEliminar implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				Sistema s = new Sistema();
				if (s.eliminarBoletoNombre(boletos, bol.getInformacionPasajero().getNombre())) {
					JOptionPane.showMessageDialog(null, "Boleto eliminado correctamente", "Boleto eliminado", JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}

			} catch (BoletoNoEncontrado ex) {
				JOptionPane.showMessageDialog(null, "Error al encontrar boleto", "Boleto no encontrado", JOptionPane.ERROR_MESSAGE);
			} catch (NoSePuedeBorrarArchivo ex) {
				JOptionPane.showMessageDialog(null, "Error al borrar archivo", "Archivo no borrado", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

}
