package interfazproyecto;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import java.awt.GridLayout;

/**
 *
 * @author javier-arl
 */
public class PanelFormularioNacional extends JPanel {

	private JButton cancelar = new JButton("Cancelar");
	private JButton guardar = new JButton("Guardar");

	protected JTextField curp = new JTextField();
	protected JTextField nombre = new JTextField();
	protected JTextField edad = new JTextField();
	protected JTextField genero = new JTextField();
	protected JTextField numVuelo = new JTextField();
	protected JTextField aerolinea = new JTextField();
	protected JTextField destino = new JTextField();
	protected JTextField asiento = new JTextField();
	protected Color fondo = new Color(175, 235, 255);
	protected Color boton = new Color(5, 186, 246);
	protected Font fuente = new Font("Dosis", Font.PLAIN, 13);

	public PanelFormularioNacional() {

		this.setBackground(fondo);

		cancelar.setFont(fuente);
		cancelar.setForeground(Color.WHITE);
		cancelar.setBackground(boton);

		guardar.setFont(fuente);
		guardar.setForeground(Color.WHITE);
		guardar.setBackground(boton);

		setLayout(new GridLayout(10, 2, 10, 10));

		add(new JLabel("Ingrese el CURP:"));
		curp.setToolTipText("CURP");
		add(curp);

		add(new JLabel("Ingrese el nombre del pasajero:"));
		nombre.setToolTipText("Nombre Pasajero");
		add(nombre);

		add(new JLabel("Ingrese la edad del pasajero:"));
		edad.setToolTipText("Edad");
		add(edad);

		add(new JLabel("Ingrese el genero del pasajero:"));
		genero.setToolTipText("Género (f/m)");
		add(genero);

		add(new JLabel("Ingrese el número de vuelo:"));
		numVuelo.setToolTipText("Número de vuelo");
		add(numVuelo);

		add(new JLabel("Ingrese la aerolinea:"));
		aerolinea.setToolTipText("Nombre Aerolinea");
		add(aerolinea);

		add(new JLabel("Ingrese el destino:"));
		destino.setToolTipText("Destino");
		add(destino);

		add(new JLabel("Ingrese el numero de asiento:"));
		asiento.setToolTipText("Numero de asiento");
		add(asiento);

		add(cancelar);
		add(guardar);
	}

	public PanelFormularioNacional(int i) {

	}

	/**
	 * @return the cancelar
	 */
	public JButton getCancelar() {
		return cancelar;
	}

	/**
	 * @param cancelar the cancelar to set
	 */
	public void setCancelar(JButton cancelar) {
		this.cancelar = cancelar;
	}

	/**
	 * @return the guardar
	 */
	public JButton getGuardar() {
		return guardar;
	}

	/**
	 * @param guardar the guardar to set
	 */
	public void setGuardar(JButton guardar) {
		this.guardar = guardar;
	}

	/**
	 * @return the curp
	 */
	public JTextField getCurp() {
		return curp;
	}

	/**
	 * @param curp the curp to set
	 */
	public void setCurp(JTextField curp) {
		this.curp = curp;
	}

	/**
	 * @return the nombre
	 */
	public JTextField getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(JTextField nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the edad
	 */
	public JTextField getEdad() {
		return edad;
	}

	/**
	 * @param edad the edad to set
	 */
	public void setEdad(JTextField edad) {
		this.edad = edad;
	}

	/**
	 * @return the genero
	 */
	public JTextField getGenero() {
		return genero;
	}

	/**
	 * @param genero the genero to set
	 */
	public void setGenero(JTextField genero) {
		this.genero = genero;
	}

	/**
	 * @return the numVuelo
	 */
	public JTextField getNumVuelo() {
		return numVuelo;
	}

	/**
	 * @param numVuelo the numVuelo to set
	 */
	public void setNumVuelo(JTextField numVuelo) {
		this.numVuelo = numVuelo;
	}

	/**
	 * @return the aerolinea
	 */
	public JTextField getAerolinea() {
		return aerolinea;
	}

	/**
	 * @param aerolinea the aerolinea to set
	 */
	public void setAerolinea(JTextField aerolinea) {
		this.aerolinea = aerolinea;
	}

	/**
	 * @return the destino
	 */
	public JTextField getDestino() {
		return destino;
	}

	/**
	 * @param destino the destino to set
	 */
	public void setDestino(JTextField destino) {
		this.destino = destino;
	}

	/**
	 * @return the asiento
	 */
	public JTextField getAsiento() {
		return asiento;
	}

	/**
	 * @param asiento the asiento to set
	 */
	public void setAsiento(JTextField asiento) {
		this.asiento = asiento;
	}

}
