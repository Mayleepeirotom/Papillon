package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.panels.ReminderListPanel;

/**
 * La classe <code>CardMouseListener</code> gère les événements de clic
 * sur une carte de rappel pour ouvrir ou fermer son contenu.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 * @see ReminderListPanel
 */
public class CardMouseListener implements MouseListener {
    
    /**
     * La carte de rappel associée.
     */
    private ReminderCard carte;
    
    /**
     * Le panneau de liste des rappels.
     */
    private ReminderListPanel panelListe;
    
    /**
     * Constructeur de CardMouseListener.
     *
     * @param carte la carte de rappel associée
     * @param panelListe le panneau de liste des rappels
     */
    public CardMouseListener(ReminderCard carte, ReminderListPanel panelListe) {
        this.carte = carte;
        this.panelListe = panelListe;
    }
    
    
    /**
     * Méthode appelée lors d'un clic simple sur la carte.
     * Bascule la visibilité du contenu si le rappel a un contenu.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseClicked(MouseEvent evenement) {
        if (evenement.getClickCount() == 1) {
            if (this.carte.hasContent()) {
                boolean estActuellementOuverte = this.carte.isContentVisible();
                if (estActuellementOuverte) {
                    this.panelListe.onCardClosed(this.carte);
                } else {
                    this.panelListe.onCardOpened(this.carte);
                }
                this.carte.toggleContentVisibility();
            }
        }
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

    /**
     * Méthode appelée lorsque la souris entre dans la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseEntered(MouseEvent evenement) {
    }

    /**
     * Méthode appelée lorsque la souris sort de la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseExited(MouseEvent evenement) {
    }
}
