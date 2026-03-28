package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;

/**
 * La classe <code>SettingsNavigationListener</code> gère les événements de clic
 * sur les boutons de navigation dans la boîte de dialogue de paramètres.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 */
public class SettingsNavigationListener implements ActionListener {
    
    /**
     * La boîte de dialogue de paramètres associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * Indique si le bouton correspond au panneau d'apparence (true) ou de thèmes (false).
     */
    private boolean estApparence;
    
    /**
     * Constructeur de SettingsNavigationListener.
     *
     * @param dialogue la boîte de dialogue de paramètres
     * @param estApparence true pour le panneau d'apparence, false pour le panneau de thèmes
     */
    public SettingsNavigationListener(SettingsDialog dialogue, boolean estApparence) {
        this.dialogue = dialogue;
        this.estApparence = estApparence;
    }
    
    /**
     * Traite l'événement de clic sur le bouton de navigation.
     * Affiche le panneau correspondant.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        if (this.estApparence) {
            this.dialogue.afficherApparence();
        } else {
            this.dialogue.afficherThemes();
        }
    }
}
