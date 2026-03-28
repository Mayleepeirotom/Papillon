package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;

/**
 * La classe <code>SettingsDialogListener</code> gère les événements
 * des boutons de la boîte de dialogue de paramètres.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 */
public class SettingsDialogListener implements ActionListener {
    
    /**
     * Constante pour l'action de sauvegarde.
     */
    public static final int ACTION_SAVE = 1;
    
    /**
     * Constante pour l'action d'annulation.
     */
    public static final int ACTION_CANCEL = 2;
    
    /**
     * Constante pour l'action d'ajout de thème.
     */
    public static final int ACTION_ADD_THEME = 3;
    
    /**
     * La boîte de dialogue associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * L'action à effectuer lors du clic.
     */
    private int action;
    
    /**
     * Constructeur de SettingsDialogListener.
     *
     * @param dialogue la boîte de dialogue associée
     * @param action l'action à effectuer (ACTION_SAVE, ACTION_CANCEL ou ACTION_ADD_THEME)
     */
    public SettingsDialogListener(SettingsDialog dialogue, int action) {
        this.dialogue = dialogue;
        this.action = action;
    }
    
    /**
     * Traite l'événement de clic sur le bouton.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        switch (action) {
            case ACTION_SAVE:
                dialogue.onOk();
                break;
            case ACTION_CANCEL:
                dialogue.onCancel();
                break;
            case ACTION_ADD_THEME:
                dialogue.onAddTheme();
                break;
        }
    }
}
