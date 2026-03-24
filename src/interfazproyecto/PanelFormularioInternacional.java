package interfazproyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import java.time.LocalDate;

/**
 *
 * @author javier-arl
 */
public class PanelFormularioInternacional extends JPanel {

	private JButton cancelar = new JButton("Cancelar");
	private JButton guardar = new JButton("Guardar");
	private JComboBox tipoVisa = new JComboBox();
	private JComboBox dia = new JComboBox();
	private JComboBox mes = new JComboBox();
	private JComboBox anio = new JComboBox();

	protected JTextField nombre = new JTextField();
	protected JTextField edad = new JTextField();
	protected JTextField genero = new JTextField();
	protected JTextField numVuelo = new JTextField();
	protected JTextField aerolinea = new JTextField();
	protected JTextField destino = new JTextField();
	protected JTextField visa = new JTextField();
	protected JTextField asiento = new JTextField();
	protected JTextField pasaporte = new JTextField();

	public PanelFormularioInternacional(int i) {

	}

	public PanelFormularioInternacional() {
		LocalDate fechaActual = LocalDate.now();
		Color fondo = new Color(175, 235, 255);
		this.setBackground(fondo);

		Color boton = new Color(5, 186, 246);
		Font fuente = new Font("Dosis", Font.PLAIN, 13);

		cancelar.setFont(fuente);
		cancelar.setForeground(Color.WHITE);
		cancelar.setBackground(boton);

		guardar.setFont(fuente);
		guardar.setForeground(Color.WHITE);
		guardar.setBackground(boton);

		setLayout(new GridLayout(15, 2, 10, 10));

		//Poner numero pasaporte
		add(new JLabel("Ingrese el número de visa:"));
		nombre.setToolTipText("Número de visa");
		add(visa);

		add(new JLabel("Ingrese el numero de pasaporte:"));
		pasaporte.setToolTipText("Numero de pasaporte");
		add(pasaporte);

		//Tipo visa
		add(new JLabel("Elija el tipo de visa"));
		tipoVisa.addItem("Atencion Medica");
		tipoVisa.addItem("Trabajo");
		tipoVisa.addItem("Turista");
		add(tipoVisa);

		//Vigencia Visa
		add(new JLabel("ELija el anio de vencimiento"));
		for (int i = fechaActual.getYear(); i <= fechaActual.getYear() + 10; i++) {
			anio.addItem(i);
		}
		add(anio);

		add(new JLabel("ELija el mes de vencimiento"));
		for (int i = 1; i < 13; i++) {
			mes.addItem(i);
		}
		add(mes);

		add(new JLabel("ELija el dia de vencimiento"));
		for (int i = 1; i < 32; i++) {
			dia.addItem(i);
		}
		add(dia);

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

		add(new JLabel("Ingrese el numero del asiento:"));
		asiento.setToolTipText("Numero de asiento");
		add(asiento);

		add(cancelar);
		add(guardar);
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
	 * @return the visa
	 */
	public JTextField getVisa() {
		return visa;
	}

	/**
	 * @param visa the visa to set
	 */
	public void setVisa(JTextField visa) {
		this.visa = visa;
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

	/**
	 * @return the pasaporte
	 */
	public JTextField getPasaporte() {
		return pasaporte;
	}

	/**
	 * @param pasaporte the pasaporte to set
	 */
	public void setPasaporte(JTextField pasaporte) {
		this.pasaporte = pasaporte;
	}

	/**
	 * @return the tipoVisa
	 */
	public JComboBox getTipoVisa() {
		return tipoVisa;
	}

	/**
	 * @param tipoVisa the tipoVisa to set
	 */
	public void setTipoVisa(JComboBox tipoVisa) {
		this.tipoVisa = tipoVisa;
	}

	/**
	 * @return the dia
	 */
	public JComboBox getDia() {
		return dia;
	}

	/**
	 * @param dia the dia to set
	 */
	public void setDia(JComboBox dia) {
		this.dia = dia;
	}

	/**
	 * @return the mes
	 */
	public JComboBox getMes() {
		return mes;
	}

	/**
	 * @param mes the mes to set
	 */
	public void setMes(JComboBox mes) {
		this.mes = mes;
	}

	/**
	 * @return the anio
	 */
	public JComboBox getAnio() {
		return anio;
	}

	/**
	 * @param anio the anio to set
	 */
	public void setAnio(JComboBox anio) {
		this.anio = anio;
	}

}
