package Codigo;

/**
 *
 * @author javier-arl
 */
public class Internacional extends Vuelo {

	private int numeroPasaporte;
	private Visa visa;

	public Internacional(int pas, Visa visa, int numeroVuelo, String aerolinea, String destino) {
		super(numeroVuelo, aerolinea, destino);
		this.numeroPasaporte = pas;
		this.visa = visa;
	}

	public Internacional() {

	}

	/**
	 * @return the numeroPasaporte
	 */
	public int getNumeroPasaporte() {
		return numeroPasaporte;
	}

	/**
	 * @param numeroPasaporte the numeroPasaporte to set
	 */
	public void setNumeroPasaporte(int numeroPasaporte) {
		this.numeroPasaporte = numeroPasaporte;
	}

	/**
	 * @return the visa
	 */
	public Visa getVisa() {
		return visa;
	}

	/**
	 * @param visa the visa to set
	 */
	public void setVisa(Visa visa) {
		this.visa = visa;
	}

}
