package fr.sarahmaylee.papillon.ui.components;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * La classe <code>PanelBoutons</code> représente un panneau avec un fond
 * personnalisé de couleur claire pour contenir des boutons (settings et ajout)
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class PanelBoutons extends JPanel {
    
    
    /**
     * Constructeur de PanelBoutons.
     */
    public PanelBoutons() {
        super();
    }
    
    /**
     * Dessine le fond personnalisé du panneau.
     *
     * @param pinceau le pinceau pour dessiner
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();
        
        secondPinceau.setColor(new Color(240, 242, 245));
        secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        
        secondPinceau.dispose();
        super.paintComponent(pinceau);
    }
}
