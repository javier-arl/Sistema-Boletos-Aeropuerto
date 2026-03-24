package Codigo;

/**
 *
 * @author javier-arl
 */
public abstract class Pasajero implements java.io.Serializable {

	private float precioPrimeraClase;
	private String nombre;
	private int edad;
	private char genero;
	private byte numeroMaletas;
	private Equipaje equipaje;

	public Pasajero() {

	}

	public Pasajero(byte numeroMaletas, Equipaje equipaje) {
		this.numeroMaletas = numeroMaletas;
		this.equipaje = equipaje;
	}

	public Pasajero(String nom, int edad, char gen, byte numeroMaletas, Equipaje equipaje) {
		this.nombre = nom;
		this.edad = edad;
		this.genero = gen;
		this.numeroMaletas = numeroMaletas;
		this.equipaje = equipaje;
	}

	public Pasajero(byte numeroMaletas, Equipaje equipaje, float primeraClase) {
		this.numeroMaletas = numeroMaletas;
		this.equipaje = equipaje;
		this.precioPrimeraClase = primeraClase;
	}

	public abstract void calcularPrecioBoleto(Boleto bol);

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @param nombre the nombre to set
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	/**
	 * @return the edad
	 */
	public int getEdad() {
		return edad;
	}

	/**
	 * @param edad the edad to set
	 */
	public void setEdad(int edad) {
		this.edad = edad;
	}

	/**
	 * @return the genero
	 */
	public char getGenero() {
		return genero;
	}

	/**
	 * @param genero the genero to set
	 */
	public void setGenero(char genero) {
		this.genero = genero;
	}

	/**
	 * @return the numeroMaletas
	 */
	public byte getNumeroMaletas() {
		return numeroMaletas;
	}

	/**
	 * @param numeroMaletas the numeroMaletas to set
	 */
	public void setNumeroMaletas(byte numeroMaletas) {
		this.numeroMaletas = numeroMaletas;
	}

	/**
	 * @return the equipaje
	 */
	public Equipaje getEquipaje() {
		return equipaje;
	}

	/**
	 * @param equipaje the equipaje to set
	 */
	public void setEquipaje(Equipaje equipaje) {
		this.equipaje = equipaje;
	}

	/**
	 * @return the precioPrimeraClase
	 */
	public float getPrecioPrimeraClase() {
		return precioPrimeraClase;
	}

	/**
	 * @param precioPrimeraClase the precioPrimeraClase to set
	 */
	public void setPrecioPrimeraClase(float precioPrimeraClase) {
		this.precioPrimeraClase = precioPrimeraClase;
	}

}
