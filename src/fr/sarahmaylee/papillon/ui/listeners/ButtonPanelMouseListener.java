package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import fr.sarahmaylee.papillon.ui.components.ReminderCard;

/**
 * La classe <code>ButtonPanelMouseListener</code> gère les événements de souris
 * pour afficher et masquer les boutons d'action d'une carte de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 */
public class ButtonPanelMouseListener implements MouseListener {
    
    /**
     * La carte de rappel associée.
     */
    private ReminderCard carte;
    
    /**
     * Constructeur de ButtonPanelMouseListener.
     *
     * @param carte la carte de rappel associée
     */
    public ButtonPanelMouseListener(ReminderCard carte) {
        this.carte = carte;
    }
    
    /**
     * Méthode appelée lorsque la souris entre dans la zone de la carte.
     * Affiche les boutons d'action et marque la carte comme survolée.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseEntered(MouseEvent evenement) {
        this.carte.afficherBoutons();
        this.carte.setEstSurvole(true);
    }
    
    /**
     * Méthode appelée lorsque la souris sort de la zone de la carte.
     * Cache les boutons d'action et marque la carte comme non survolée.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseExited(MouseEvent evenement) {
        this.carte.cacherBoutons();
        this.carte.setEstSurvole(false);
    }
    
    /**
     * Méthode appelée lors d'un clic de souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseClicked(MouseEvent evenement) {
    }
    
    /**
     * Méthode appelée lors d'un appui sur le bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mousePressed(MouseEvent evenement) {
    }
    
    /**
     * Méthode appelée lors d'un relâchement du bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseReleased(MouseEvent evenement) {
    }
}
