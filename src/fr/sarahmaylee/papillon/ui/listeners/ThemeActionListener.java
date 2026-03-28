package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;

/**
 * La classe <code>ThemeActionListener</code> gère les événements de clic
 * sur les boutons d'action pour un thème (édition ou suppression).
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 * @see Theme
 */
public class ThemeActionListener implements ActionListener {
    
    /**
     * La boîte de dialogue de paramètres associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * Le thème associé à cette action.
     */
    private Theme theme;
    
    /**
     * Indique si l'action est une édition (true) ou une suppression (false).
     */
    private boolean estEdition; 
    
    /**
     * Constructeur de ThemeActionListener.
     *
     * @param dialogue la boîte de dialogue de paramètres
     * @param theme le thème associé
     * @param estEdition true pour édition, false pour suppression
     */
    public ThemeActionListener(SettingsDialog dialogue, Theme theme, boolean estEdition) {
        this.dialogue = dialogue;
        this.theme = theme;
        this.estEdition = estEdition;
    }
    
    /**
     * Traite l'événement de clic sur le bouton d'action.
     * Effectue l'édition ou la suppression selon l'action configurée.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        if (estEdition) {
            dialogue.editTheme(theme);
        } else {
            dialogue.deleteTheme(theme);
        }
    }
}
