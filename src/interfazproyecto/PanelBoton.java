package interfazproyecto;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class PanelBoton extends JPanel{
    
    private JButton cancelar= new JButton("Cancelar");
    private Color boton;
    private Font fuente;
    private Color fondo;
    public PanelBoton(){
        
        fondo = new Color(175,235,255);
        this.setBackground(fondo);
        
        boton = new Color(5, 186, 246);
        fuente= new Font("Dosis", Font.PLAIN, 17);
        
        cancelar.setForeground(Color.WHITE);
        cancelar.setBackground(boton);
        cancelar.setFont(fuente);
        
        add(cancelar);
    }

    /**
     * @return the cancelar
     */
    public JButton getCancelar() {
        return cancelar;
    }
}
