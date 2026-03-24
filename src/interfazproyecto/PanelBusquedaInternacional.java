package interfazproyecto;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelBusquedaInternacional extends PanelFormularioInternacional{
    
    private JTextField clase = new JTextField();
    private JTextField precioE = new JTextField();
    private JTextField numVisa = new JTextField();
    private JTextField tipoVisaT = new JTextField();
    private JTextField vigencia = new JTextField();
    private JButton regresar = new JButton("Regresar");    
    
    private JTextField precioVuelo = new JTextField();
    private JTextField folio = new JTextField();
    private JTextField maleta1 = new JTextField();
    private JTextField maleta2 = new JTextField();
    private JTextField maleta3 = new JTextField();
    
    public PanelBusquedaInternacional(){
        super(1);
        Color fondo = new Color(175,235,255);
        this.setBackground(fondo);
        
        Color boton = new Color(5, 186, 246);
        Font fuente= new Font("Dosis", Font.PLAIN, 17);
        
        regresar.setForeground(Color.WHITE);
        regresar.setBackground(boton);
        regresar.setFont(fuente);
         
        setLayout(new GridLayout(18 , 2, 10, 10));
        
        add(new JLabel("Folio: "));
        add(folio);
        
        add(new JLabel("Clase del boleto: "));
        add(clase);
        
        add(new JLabel("Precio Vuelo:"));
        add(precioVuelo);

        add(new JLabel("Precio Equipaje:"));
        add(precioE);
        
        add(new JLabel("Peso maleta 1:"));
        add(maleta1);
        add(new JLabel("Peso maleta 2:"));
        add(maleta2);
        add(new JLabel("Peso maleta 3:"));
        add(maleta3);
        
        add(new JLabel("Número Visa:"));
        add(numVisa);
        
        add(new JLabel("Tipo de Visa:"));
        add(tipoVisaT);
        
        add(new JLabel("Vigencia de Visa:"));
        add(vigencia);
        
        add(new JLabel("Nombre del pasajero:"));
        add(nombre);
        
        add(new JLabel("Edad del pasajero:"));
        add(edad);
        
        add(new JLabel("Genero del pasajero:"));
        add(genero);
        
        add(new JLabel("Número de vuelo:"));
        add(numVuelo);
        
        add(new JLabel("Aerolinea:"));
        add(aerolinea);
        
        add(new JLabel("Destino:"));
        add(destino);
        
        add(new JLabel("Numero de asiento:"));
        add(asiento);
        
        //cancelar.addActionListener(al);
        //guardar.addActionListener(al);
        
        add(regresar);
        
        
    }

    /**
     * @return the clase
     */
    public JTextField getClase() {
        return clase;
    }

    /**
     * @param clase the clase to set
     */
    public void setClase(JTextField clase) {
        this.clase = clase;
    }

    /**
     * @return the precioE
     */
    public JTextField getPrecioE() {
        return precioE;
    }

    /**
     * @param precioE the precioE to set
     */
    public void setPrecioE(JTextField precioE) {
        this.precioE = precioE;
    }

    /**
     * @return the numVisa
     */
    public JTextField getNumVisa() {
        return numVisa;
    }

    /**
     * @param numVisa the numVisa to set
     */
    public void setNumVisa(JTextField numVisa) {
        this.numVisa = numVisa;
    }

    /**
     * @return the tipoVisa
     */
    public JTextField getTipoVisaT() {
        return tipoVisaT;
    }

    /**
     * @param tipoVisa the tipoVisa to set
     */
    public void setTipoVisaT(JTextField tipoVisa) {
        this.tipoVisaT = tipoVisa;
    }

    /**
     * @return the vigencia
     */
    public JTextField getVigencia() {
        return vigencia;
    }

    /**
     * @param vigencia the vigencia to set
     */
    public void setVigencia(JTextField vigencia) {
        this.vigencia = vigencia;
    }

    /**
     * @return the nombre
     */
    public JTextField getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(JTextField nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the edad
     */
    public JTextField getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(JTextField edad) {
        this.edad = edad;
    }

    /**
     * @return the genero
     */
    public JTextField getGenero() {
        return genero;
    }

    /**
     * @param genero the genero to set
     */
    public void setGenero(JTextField genero) {
        this.genero = genero;
    }

    /**
     * @return the numVuelo
     */
    public JTextField getNumVuelo() {
        return numVuelo;
    }

    /**
     * @param numVuelo the numVuelo to set
     */
    public void setNumVuelo(JTextField numVuelo) {
        this.numVuelo = numVuelo;
    }

    /**
     * @return the aerolinea
     */
    public JTextField getAerolinea() {
        return aerolinea;
    }

    /**
     * @param aerolinea the aerolinea to set
     */
    public void setAerolinea(JTextField aerolinea) {
        this.aerolinea = aerolinea;
    }

    /**
     * @return the destino
     */
    public JTextField getDestino() {
        return destino;
    }

    /**
     * @param destino the destino to set
     */
    public void setDestino(JTextField destino) {
        this.destino = destino;
    }

    /**
     * @return the asiento
     */
    public JTextField getAsiento() {
        return asiento;
    }

    /**
     * @param asiento the asiento to set
     */
    public void setAsiento(JTextField asiento) {
        this.asiento = asiento;
    }


    /**
     * @return the regresar
     */
    public JButton getRegresar() {
        return regresar;
    }

    /**
     * @param regresar the regresar to set
     */
    public void setRegresar(JButton regresar) {
        this.regresar = regresar;
    }

    /**
     * @return the precioVuelo
     */
    public JTextField getPrecioVuelo() {
        return precioVuelo;
    }

    /**
     * @return the folio
     */
    public JTextField getFolio() {
        return folio;
    }

    /**
     * @return the maleta1
     */
    public JTextField getMaleta1() {
        return maleta1;
    }

    /**
     * @return the maleta2
     */
    public JTextField getMaleta2() {
        return maleta2;
    }

    /**
     * @return the maleta3
     */
    public JTextField getMaleta3() {
        return maleta3;
    }
    
    
}
