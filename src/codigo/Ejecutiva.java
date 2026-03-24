package Codigo;

/**
 *
 * @author javier-arl
 */
public class Ejecutiva extends Pasajero {

	public Ejecutiva() {
		super((byte) 2, new Equipaje());
	}

	public Ejecutiva(String nom, int edad, char gen, Equipaje equipaje) {
		super(nom, edad, gen, (byte) 2, equipaje);
	}

	public Ejecutiva(float primeraClase) {
		super((byte) 3, new Equipaje(), primeraClase);
	}

	@Override
	public void calcularPrecioBoleto(Boleto bol) {
		bol.setCosto(this.getPrecioPrimeraClase() * (float) 0.7);
	}

}
