package fr.sarahmaylee.papillon.ui.components;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * La classe <code>PanelFondPersonnalise</code> représente un panneau avec un fond
 * personnalisé de couleur claire et une bordure supérieure subtile.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class PanelFondPersonnalise extends JPanel {
    
    
    /**
     * Constructeur de PanelFondPersonnalise.
     */
    public PanelFondPersonnalise() {
        super();
    }
    
    /**
     * Dessine le fond personnalisé du panneau avec une bordure supérieure.
     *
     * @param pinceau le pinceau pour dessiner
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();
        
        secondPinceau.setColor(new Color(248, 249, 250));
        secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        
        secondPinceau.setColor(new Color(230, 232, 235));
        secondPinceau.fillRect(0, 0, this.getWidth(), 1);
        
        secondPinceau.dispose();
        super.paintComponent(pinceau);
    }
}
