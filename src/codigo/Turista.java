package Codigo;

/**
 *
 * @author javier-arl
 */
public class Turista extends Pasajero {

	public Turista() {
		super((byte) 1, new Equipaje());
	}

	public Turista(String nom, int edad, char gen, Equipaje equipaje) {
		super(nom, edad, gen, (byte) 1, equipaje);
	}

	public Turista(float primeraClase) {
		super((byte) 3, new Equipaje(), primeraClase);
	}

	@Override
	public void calcularPrecioBoleto(Boleto bol) {
		bol.setCosto(this.getPrecioPrimeraClase() * (float) 0.5);
	}

}
