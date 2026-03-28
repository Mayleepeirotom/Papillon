package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;

/**
 * La classe <code>SettingsFontSizeListener</code> gère les événements de clic
 * sur les boutons de modification de la taille de police dans les paramètres.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 */
public class SettingsFontSizeListener implements ActionListener {
    
    /**
     * La boîte de dialogue de paramètres associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * L'incrément à appliquer à la taille de police.
     */
    private int increment; 
    
    /**
     * Constructeur de SettingsFontSizeListener.
     *
     * @param dialogue la boîte de dialogue de paramètres
     * @param increment l'incrément à appliquer (positif pour augmenter, négatif pour diminuer)
     */
    public SettingsFontSizeListener(SettingsDialog dialogue, int increment) {
        this.dialogue = dialogue;
        this.increment = increment;
    }
    
    /**
     * Traite l'événement de clic sur le bouton.
     * Change la taille de la police selon l'incrément.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        dialogue.changeFontSize(increment);
    }
}
