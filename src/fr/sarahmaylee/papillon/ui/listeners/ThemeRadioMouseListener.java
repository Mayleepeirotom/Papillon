package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import fr.sarahmaylee.papillon.ui.components.ThemeRadioButton;

/**
 * La classe <code>ThemeRadioMouseListener</code> gère les événements de clic
 * sur le carré de thème pour sélectionner le bouton radio associé.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ThemeRadioButton
 */
public class ThemeRadioMouseListener implements MouseListener {
    
    /**
     * Le bouton radio de thème associé.
     */
    private ThemeRadioButton themeButton;
    
    /**
     * Constructeur de ThemeRadioMouseListener.
     *
     * @param themeButton le bouton radio de thème associé
     */
    public ThemeRadioMouseListener(ThemeRadioButton themeButton) {
        this.themeButton = themeButton;
    }
    
    /**
     * Méthode appelée lors d'un clic sur le carré de thème.
     * Simule un clic sur le bouton radio associé.
     *
     * @param evenement l'événement de souris
     */
    public void mouseClicked(MouseEvent evenement) {
        this.themeButton.getRadioButton().doClick();
    }
    
    /**
     * Méthode appelée lorsque la souris entre dans la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    public void mouseEntered(MouseEvent evenement) {}
    
    /**
     * Méthode appelée lorsque la souris sort de la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    public void mouseExited(MouseEvent evenement) {}
    
    /**
     * Méthode appelée lors d'un appui sur le bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    public void mousePressed(MouseEvent evenement) {}
    
    /**
     * Méthode appelée lors d'un relâchement du bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    public void mouseReleased(MouseEvent evenement) {}
}
