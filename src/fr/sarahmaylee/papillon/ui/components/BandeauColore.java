package fr.sarahmaylee.papillon.ui.components;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * La classe <code>BandeauColore</code> représente un panneau vertical coloré
 * utilisé comme bandeau latéral dans les cartes de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class BandeauColore extends JPanel {
    
    /**
     * Couleur du bandeau.
     */
    private Color couleur;
    
    /**
     * Constructeur de BandeauColore.
     * Initialise le bandeau avec une couleur grise par défaut.
     */
    public BandeauColore() {
        this.couleur = Color.GRAY;
        this.setOpaque(true);
    }
    
    
    /**
     * Modifie la couleur du bandeau.
     *
     * @param couleur la nouvelle couleur du bandeau
     */
    public void setCouleur(Color couleur) {
        this.couleur = couleur;
        this.repaint();
    }
    
    /**
     * Dessine le bandeau coloré.
     *
     * @param pinceau le pinceau pour dessiner
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();
        
        int largeur = this.getWidth();
        int hauteur = this.getHeight();
        
        if (largeur <= 0) {
            largeur = 8;
        }
        if (hauteur <= 0) {
            hauteur = 1;
        }
        
        secondPinceau.setColor(this.couleur);
        secondPinceau.fillRect(0, 0, largeur, hauteur);
        
        secondPinceau.dispose();
    }
}
