package Codigo;

/**
 *
 * @author javier-arl
 */
public abstract class Vuelo implements java.io.Serializable {

	private int numeroVuelo;
	private String aerolinea;
	private String destino;

	public Vuelo() {

	}

	public Vuelo(int numeroVuelo, String aerolinea, String destino) {
		this.numeroVuelo = numeroVuelo;
		this.aerolinea = aerolinea;
		this.destino = destino;
	}

	/**
	 * @return the numeroVuelo
	 */
	public int getNumeroVuelo() {
		return numeroVuelo;
	}

	/**
	 * @param numeroVuelo the numeroVuelo to set
	 */
	public void setNumeroVuelo(int numeroVuelo) {
		this.numeroVuelo = numeroVuelo;
	}

	/**
	 * @return the aerolinea
	 */
	public String getAerolinea() {
		return aerolinea;
	}

	/**
	 * @param aerolinea the aerolinea to set
	 */
	public void setAerolinea(String aerolinea) {
		this.aerolinea = aerolinea;
	}

	/**
	 * @return the destino
	 */
	public String getDestino() {
		return destino;
	}

	/**
	 * @param destino the destino to set
	 */
	public void setDestino(String destino) {
		this.destino = destino;
	}

}
