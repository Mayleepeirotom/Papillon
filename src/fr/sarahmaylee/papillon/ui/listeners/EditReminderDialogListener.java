package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.EditReminderDialog;

/**
 * La classe <code>EditReminderDialogListener</code> gère les événements
 * des boutons de la boîte de dialogue de modification de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see EditReminderDialog
 */
public class EditReminderDialogListener implements ActionListener {
    
    /**
     * Constante pour l'action de sauvegarde.
     */
    public static final int ACTION_SAVE = 1;
    
    /**
     * Constante pour l'action d'annulation.
     */
    public static final int ACTION_CANCEL = 2;
    
    /**
     * La boîte de dialogue associée.
     */
    private EditReminderDialog dialogue;
    
    /**
     * L'action à effectuer lors du clic.
     */
    private int action;
    
    /**
     * Constructeur de EditReminderDialogListener.
     *
     * @param dialogue la boîte de dialogue associée
     * @param action l'action à effectuer (ACTION_SAVE ou ACTION_CANCEL)
     */
    public EditReminderDialogListener(EditReminderDialog dialogue, int action) {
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
                dialogue.onSave();
                break;
            case ACTION_CANCEL:
                dialogue.onCancel();
                break;
        }
    }
}
