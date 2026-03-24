package Codigo;

/**
 *
 * @author javier-arl
 */
public class Maleta implements java.io.Serializable {

	private int peso;

	public Maleta() {

	}

	public Maleta(int peso) {
		this.peso = peso;
	}

	/**
	 * @return the peso
	 */
	public int getPeso() {
		return peso;
	}

	/**
	 * @param peso the peso to set
	 */
	public void setPeso(int peso) {
		this.peso = peso;
	}

}
