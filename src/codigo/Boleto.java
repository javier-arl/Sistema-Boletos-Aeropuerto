package Codigo;
import java.io.*;

public class Boleto implements Serializable{
    private int numeroAsiento;
    private Pasajero informacionPasajero;
    private Vuelo informacionVuelo;
    private float costo;
    private int folio;
    public Boleto(){
        
    }
    
    public Boleto(int numasiento, Pasajero informacionPasajero, Vuelo informacionVuelo, float costo){
        this.numeroAsiento=numasiento;
        this.informacionPasajero=informacionPasajero;
        this.informacionVuelo=informacionVuelo;
        this.costo = costo;
    }
    

    /**
     * @return the numeroAsiento
     */
    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    /**
     * @param numeroAsiento the numeroAsiento to set
     */
    public void setNumeroAsiento(int numeroAsiento) {
        this.numeroAsiento = numeroAsiento;
    }

    /**
     * @return the informacionPasajero
     */
    public Pasajero getInformacionPasajero() {
        return informacionPasajero;
    }

    /**
     * @param informacionPasajero the informacionPasajero to set
     */
    public void setInformacionPasajero(Pasajero informacionPasajero) {
        this.informacionPasajero = informacionPasajero;
    }

    /**
     * @return the informacionVuelo
     */
    public Vuelo getInformacionVuelo() {
        return informacionVuelo;
    }

    /**
     * @param informacionVuelo the informacionVuelo to set
     */
    public void setInformacionVuelo(Vuelo informacionVuelo) {
        this.informacionVuelo = informacionVuelo;
    }

    /**
     * @return the costo
     */
    public float getCosto() {
        return costo;
    }

    /**
     * @param costo the costo to set
     */
    public void setCosto(float costo) {
        this.costo = costo;
    }

    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }
    
    
}
