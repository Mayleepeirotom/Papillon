package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;

/**
 * La classe <code>FilterCheckBoxListener</code> gère les événements de changement
 * d'état d'une case à cocher pour filtrer les thèmes.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 * @see Theme
 */
public class FilterCheckBoxListener implements ItemListener {
    
    
    /**
     * La boîte de dialogue de paramètres associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * Le thème associé à cette case à cocher.
     */
    private Theme theme;
    
    /**
     * Constructeur de FilterCheckBoxListener.
     *
     * @param dialogue la boîte de dialogue de paramètres
     * @param theme le thème associé à cette case à cocher
     */
    public FilterCheckBoxListener(SettingsDialog dialogue, Theme theme) {
        this.dialogue = dialogue;
        this.theme = theme;
    }
    
    /**
     * Traite le changement d'état de la case à cocher.
     * Met à jour le filtre de thème selon l'état sélectionné.
     *
     * @param evenement l'événement de changement d'état
     */
    @Override
    public void itemStateChanged(ItemEvent evenement) {
        this.dialogue.mettreAJourFiltreTheme(this.theme.getId(), evenement.getStateChange() == ItemEvent.SELECTED);
    }
}
