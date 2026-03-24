package Codigo;

/**
 *
 * @author javier-arl
 */
public class PrimeraClase extends Pasajero {

	public PrimeraClase() {
		super((byte) 3, new Equipaje());
	}

	public PrimeraClase(String nom, int edad, char gen, Equipaje equipaje) {
		super(nom, edad, gen, (byte) 3, equipaje);
	}

	public PrimeraClase(float primeraClase) {
		super((byte) 3, new Equipaje(), primeraClase);
	}

	@Override
	public void calcularPrecioBoleto(Boleto bol) {
		bol.setCosto(this.getPrecioPrimeraClase());
	}

}
