package interfazproyecto;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelBusquedaSup extends JPanel {

    private JLabel nombre;
    private JLabel folio;
    private JTextField nombretxt;
    private JTextField foliotxt;
    private JButton aceptar1;
    private JButton aceptar2;

    public PanelBusquedaSup() {
        Color fondo = new Color(175,235,255);
        this.setBackground(fondo);
        
        Color boton = new Color(5, 186, 246);
        Font fuente= new Font("Dosis", Font.PLAIN, 17);
        
        nombre = new JLabel("Nombre:");
        folio = new JLabel("Folio:");
        nombretxt = new JTextField(20);
        foliotxt = new JTextField(20);
        aceptar1 = new JButton("Buscar por nombre");
        aceptar2 = new JButton("Buscar por folio");
        
        aceptar1.setBackground(boton);
        aceptar2.setBackground(boton);
        aceptar1.setFont(fuente);
        aceptar2.setFont(fuente);
        aceptar1.setForeground(Color.WHITE);
        aceptar2.setForeground(Color.WHITE);

        this.add(nombre);
        this.add(nombretxt);
        this.add(aceptar1);

        this.add(folio);
        this.add(foliotxt);
        this.add(aceptar2);
    }

    /**
     * @return the nombre
     */
    public JLabel getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(JLabel nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the folio
     */
    public JLabel getFolio() {
        return folio;
    }

    /**
     * @param folio the folio to set
     */
    public void setFolio(JLabel folio) {
        this.folio = folio;
    }

    /**
     * @return the nombretxt
     */
    public JTextField getNombretxt() {
        return nombretxt;
    }

    /**
     * @param nombretxt the nombretxt to set
     */
    public void setNombretxt(JTextField nombretxt) {
        this.nombretxt = nombretxt;
    }

    /**
     * @return the foliotxt
     */
    public JTextField getFoliotxt() {
        return foliotxt;
    }

    /**
     * @param foliotxt the foliotxt to set
     */
    public void setFoliotxt(JTextField foliotxt) {
        this.foliotxt = foliotxt;
    }

    /**
     * @return the aceptar1
     */
    public JButton getAceptar1() {
        return aceptar1;
    }

    /**
     * @param aceptar1 the aceptar1 to set
     */
    public void setAceptar1(JButton aceptar1) {
        this.aceptar1 = aceptar1;
    }

    /**
     * @return the aceptar2
     */
    public JButton getAceptar2() {
        return aceptar2;
    }

    /**
     * @param aceptar2 the aceptar2 to set
     */
    public void setAceptar2(JButton aceptar2) {
        this.aceptar2 = aceptar2;
    }

}
