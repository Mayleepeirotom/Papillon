package fr.sarahmaylee.papillon.ui.components;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JTextArea;

/**
 * La classe <code>ZoneTitreAvecLargeurLimitee</code> représente une zone de texte
 * pour le titre d'un rappel qui ajuste automatiquement sa largeur en fonction
 * de l'espace disponible et de la largeur des boutons.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class ZoneTitreAvecLargeurLimitee extends JTextArea {
    
    /**
     * Largeur des boutons affichés à côté du titre.
     */
    private int largeurBoutons;
    
    
    /**
     * Constructeur de ZoneTitreAvecLargeurLimitee.
     *
     * @param texte le texte initial du titre
     */
    public ZoneTitreAvecLargeurLimitee(String texte) {
        super(texte);
        this.largeurBoutons = 0;
    }
    
    
    /**
     * Définit la largeur des boutons pour ajuster la largeur disponible du titre.
     *
     * @param largeur la largeur des boutons en pixels
     */
    public void setLargeurBoutons(int largeur) {
        this.largeurBoutons = largeur;
    }
    
    
    /**
     * Calcule la taille préférée en tenant compte de l'espace disponible
     * et de la largeur des boutons.
     *
     * @return la dimension préférée ajustée
     */
    @Override
    public Dimension getPreferredSize() {
        Dimension dimension = super.getPreferredSize();
        Component parent = this.getParent();
        if (parent != null) {
            try {
                JPanel panelParent = (JPanel) parent;
                Component grandParent = panelParent.getParent();
                if (grandParent != null) {
                    try {
                        JPanel panelGrandParent = (JPanel) grandParent;
                        int largeurDisponible = panelGrandParent.getWidth();
                        if (largeurDisponible > 0 && this.largeurBoutons > 0) {
                            int largeurMaxTitre = Math.max(0, largeurDisponible - this.largeurBoutons - 10);
                            if (dimension.width > largeurMaxTitre) {
                                dimension.width = largeurMaxTitre;
                            }
                        }
                    } catch (ClassCastException e) {
                        // Ce n'est pas un JPanel, ignorer
                    }
                }
            } catch (ClassCastException e) {
                // Ce n'est pas un JPanel, ignorer
            }
        }
        return dimension;
    }
}

