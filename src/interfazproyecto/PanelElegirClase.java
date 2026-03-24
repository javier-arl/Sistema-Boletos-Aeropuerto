package interfazproyecto;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelElegirClase extends JPanel {

	private JLabel maleta1 = new JLabel("Ingrese Peso Maleta 1:");
	private JLabel maleta2 = new JLabel("Ingrese Peso Maleta 2:");
	private JLabel maleta3 = new JLabel("Ingrese Peso Maleta 3:");

	private JTextField peso1 = new JTextField(20);
	private JTextField peso2 = new JTextField(20);
	private JTextField peso3 = new JTextField(20);

	private JRadioButton primeraClase = new JRadioButton("Primera Clase");
	private JRadioButton ejecutiva = new JRadioButton("Ejecutiva");
	private JRadioButton turista = new JRadioButton("Turista");
	private ButtonGroup bg;

	public PanelElegirClase() {

		Color fondo = new Color(175, 235, 255);
		this.setBackground(fondo);

		primeraClase.setBackground(fondo);
		ejecutiva.setBackground(fondo);
		turista.setBackground(fondo);

		Container cont1 = new Container();
		Container cont2 = new Container();
		Container cont3 = new Container();
		Container cont4 = new Container();

		bg = new ButtonGroup();

		bg.add(primeraClase);
		bg.add(ejecutiva);
		bg.add(turista);

		cont1.setLayout(new BoxLayout(cont1, BoxLayout.X_AXIS));
		cont1.add(primeraClase);
		cont1.add(ejecutiva);
		cont1.add(turista);

		primeraClase.setSelected(true);
		cont2.setLayout(new FlowLayout());
		cont3.setLayout(new FlowLayout());
		cont4.setLayout(new FlowLayout());
		cont2.add(maleta1);
		cont2.add(peso1);
		cont3.add(maleta2);
		cont3.add(peso2);
		cont4.add(maleta3);
		cont4.add(peso3);

		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(cont1);
		add(cont2);
		add(cont3);
		add(cont4);

	}

	/**
	 * @return the maleta1
	 */
	public JLabel getMaleta1() {
		return maleta1;
	}

	/**
	 * @param maleta1 the maleta1 to set
	 */
	public void setMaleta1(JLabel maleta1) {
		this.maleta1 = maleta1;
	}

	/**
	 * @return the maleta2
	 */
	public JLabel getMaleta2() {
		return maleta2;
	}

	/**
	 * @param maleta2 the maleta2 to set
	 */
	public void setMaleta2(JLabel maleta2) {
		this.maleta2 = maleta2;
	}

	/**
	 * @return the maleta3
	 */
	public JLabel getMaleta3() {
		return maleta3;
	}

	/**
	 * @param maleta3 the maleta3 to set
	 */
	public void setMaleta3(JLabel maleta3) {
		this.maleta3 = maleta3;
	}

	/**
	 * @return the peso1
	 */
	public JTextField getPeso1() {
		return peso1;
	}

	/**
	 * @param peso1 the peso1 to set
	 */
	public void setPeso1(JTextField peso1) {
		this.peso1 = peso1;
	}

	/**
	 * @return the peso2
	 */
	public JTextField getPeso2() {
		return peso2;
	}

	/**
	 * @param peso2 the peso2 to set
	 */
	public void setPeso2(JTextField peso2) {
		this.peso2 = peso2;
	}

	/**
	 * @return the peso3
	 */
	public JTextField getPeso3() {
		return peso3;
	}

	/**
	 * @param peso3 the peso3 to set
	 */
	public void setPeso3(JTextField peso3) {
		this.peso3 = peso3;
	}

	/**
	 * @return the primeraClase
	 */
	public JRadioButton getPrimeraClase() {
		return primeraClase;
	}

	/**
	 * @param primeraClase the primeraClase to set
	 */
	public void setPrimeraClase(JRadioButton primeraClase) {
		this.primeraClase = primeraClase;
	}

	/**
	 * @return the ejecutiva
	 */
	public JRadioButton getEjecutiva() {
		return ejecutiva;
	}

	/**
	 * @param ejecutiva the ejecutiva to set
	 */
	public void setEjecutiva(JRadioButton ejecutiva) {
		this.ejecutiva = ejecutiva;
	}

	/**
	 * @return the turista
	 */
	public JRadioButton getTurista() {
		return turista;
	}

	/**
	 * @param turista the turista to set
	 */
	public void setTurista(JRadioButton turista) {
		this.turista = turista;
	}

	/**
	 * @return the bg
	 */
	public ButtonGroup getBg() {
		return bg;
	}

	/**
	 * @param bg the bg to set
	 */
	public void setBg(ButtonGroup bg) {
		this.bg = bg;
	}

}
