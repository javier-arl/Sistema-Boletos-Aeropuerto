package Codigo;

import java.time.LocalDate;

/**
 * @author javier-arl
 */
public abstract class Visa implements java.io.Serializable {

	private LocalDate vigencia;

	public Visa() {

	}

	public Visa(LocalDate vigencia) {
		this.vigencia = vigencia;
	}

	/**
	 * @return the vigencia
	 */
	public LocalDate getVigencia() {
		return vigencia;
	}

	/**
	 * @param vigencia the vigencia to set
	 */
	public void setVigencia(LocalDate vigencia) {
		this.vigencia = vigencia;
	}

}
