package interfazproyecto;

import Codigo.Boleto;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelBotones extends JPanel {

	private ArrayList<Boleto> boletos;
	private JButton bNacional = new JButton("Vender Boleto Nacional");
	private JButton bInternacional = new JButton("Vender Boleto Internacional");
	private JButton bCancelar = new JButton("Cancelar Boleto");
	private JButton bBuscar = new JButton("Buscar Boleto");
	private JButton bSalir = new JButton("Salir");

	public PanelBotones(ArrayList<Boleto> lista) {
		boletos = lista;
	}

	public PanelBotones(ActionListener cerrar, ArrayList<Boleto> lista) {
		boletos = lista;

		this.setLayout(new GridLayout(5, 1, 50, 10));

		Color fondo = new Color(175, 235, 255);
		this.setBackground(fondo);
		Color boton = new Color(5, 186, 246);
		Font fuente = new Font("Dosis", Font.PLAIN, 17);

		bNacional.setForeground(Color.WHITE);
		bNacional.setBackground(boton);
		bNacional.setFont(fuente);
		bInternacional.setForeground(Color.WHITE);
		bInternacional.setBackground(boton);
		bInternacional.setFont(fuente);
		bCancelar.setForeground(Color.WHITE);
		bCancelar.setBackground(boton);
		bCancelar.setFont(fuente);
		bBuscar.setForeground(Color.WHITE);
		bBuscar.setBackground(boton);
		bBuscar.setFont(fuente);
		bSalir.setForeground(Color.WHITE);
		bSalir.setBackground(boton);
		bSalir.setFont(fuente);

		add(bNacional);
		add(bInternacional);
		add(bCancelar);
		add(bBuscar);
		add(bSalir);

		AccionBoton oyente = new AccionBoton();

		bNacional.addActionListener(oyente);
		bInternacional.addActionListener(oyente);
		bCancelar.addActionListener(oyente);
		bBuscar.addActionListener(oyente);
		bSalir.addActionListener(cerrar);

	}

	class AccionBoton implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {

			String s = e.getActionCommand();

			if (s.compareToIgnoreCase("Vender Boleto Nacional") == 0) {

				VentanaFormulario nacional = new VentanaFormulario(boletos);

			} else {
				if (s.compareToIgnoreCase("Vender Boleto Internacional") == 0) {
					VentanaFormularioInternacional internacional = new VentanaFormularioInternacional(boletos);
				} else {
					if (s.compareToIgnoreCase("Cancelar Boleto") == 0) {
						VentanaEliminar elimina = new VentanaEliminar(boletos);
					} else {
						if (s.compareToIgnoreCase("Buscar Boleto") == 0) {
							VentanaBusqueda busqueda = new VentanaBusqueda(boletos);
						}
					}
				}
			}

		}

	}

}
