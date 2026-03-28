package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.AddReminderDialog;

/**
 * La classe <code>AddReminderDialogListener</code> gère les événements
 * des boutons de la boîte de dialogue d'ajout de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see AddReminderDialog
 */
public class AddReminderDialogListener implements ActionListener {
    
    /**
     * Constante pour l'action de validation.
     */
    public static final int ACTION_OK = 1;
    
    /**
     * Constante pour l'action d'annulation.
     */
    public static final int ACTION_CANCEL = 2;
    
    /**
     * La boîte de dialogue associée.
     */
    private AddReminderDialog dialogue;
    
    /**
     * L'action à effectuer lors du clic.
     */
    private int action;
    
    /**
     * Constructeur de AddReminderDialogListener.
     *
     * @param dialogue la boîte de dialogue associée
     * @param action l'action à effectuer (ACTION_OK ou ACTION_CANCEL)
     */
    public AddReminderDialogListener(AddReminderDialog dialogue, int action) {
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
            case ACTION_OK:
                dialogue.onOk();
                break;
            case ACTION_CANCEL:
                dialogue.onCancel();
                break;
        }
    }
}
