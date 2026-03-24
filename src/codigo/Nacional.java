package Codigo;

/**
 *
 * @author javier-arl
 */
public class Nacional extends Vuelo {

	private String curp;

	public Nacional() {

	}

	public Nacional(String curp, int numeroVuelo, String aerolinea, String destino) {
		super(numeroVuelo, aerolinea, destino);
		this.curp = curp;
	}

	/**
	 * @return the curp
	 */
	public String getCurp() {
		return curp;
	}

	/**
	 * @param curp the curp to set
	 */
	public void setCurp(String curp) {
		this.curp = curp;
	}

}
