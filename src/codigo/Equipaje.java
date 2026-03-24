package Codigo;

/**
 *
 * @author javier-arlS
 */
public class Equipaje implements java.io.Serializable {

	private int excesoEquipaje;
	private Maleta[] maletas = new Maleta[3];
	private float costoEquipaje;

	public Equipaje() {
		int i;
		for (i = 0; i < 3; i++) {
			maletas[i] = new Maleta();
		}

	}

	public Equipaje(int excesoEquipaje, Maleta[] maletas) {
		this.excesoEquipaje = excesoEquipaje;
		this.maletas = maletas;
	}

	public void calcularCostoEquipaje(Boleto bol) {
		int i;
		int exceso;
		float total = 0;
		for (i = 0; i < (int) bol.getInformacionPasajero().getNumeroMaletas(); i++) {
			if (maletas[i].getPeso() > 23) {
				exceso = bol.getInformacionPasajero().getEquipaje().getMaletas()[i].getPeso() - 23;
				if (exceso < 10) {
					total += exceso * 300;
				} else {
					exceso -= 10;
					total += 3000 + (exceso * 500);
				}
			}
		}
		this.setCostoEquipaje(total);
	}

	/**
	 * @return the excesoEquipaje
	 */
	public int getExcesoEquipaje() {
		return excesoEquipaje;
	}

	/**
	 * @param excesoEquipaje the excesoEquipaje to set
	 */
	public void setExcesoEquipaje(int excesoEquipaje) {
		this.excesoEquipaje = excesoEquipaje;
	}

	/**
	 * @return the maletas
	 */
	public Maleta[] getMaletas() {
		return maletas;
	}

	/**
	 * @param maletas the maletas to set
	 */
	public void setMaletas(Maleta[] maletas) {
		this.maletas = maletas;
	}

	/**
	 * @return the costoEquipaje
	 */
	public float getCostoEquipaje() {
		return costoEquipaje;
	}

	/**
	 * @param costoEquipaje the costoEquipaje to set
	 */
	public void setCostoEquipaje(float costoEquipaje) {
		this.costoEquipaje = costoEquipaje;
	}

}
