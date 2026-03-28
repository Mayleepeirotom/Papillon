package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.dialogs.ThemeEditorDialog;

/**
 * La classe <code>ThemeEditorDialogListener</code> gère les événements
 * des boutons de la boîte de dialogue d'édition de thème.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ThemeEditorDialog
 */
public class ThemeEditorDialogListener implements ActionListener {
    
    /**
     * Constante pour l'action de sauvegarde.
     */
    public static final int ACTION_SAVE = 1;
    
    /**
     * Constante pour l'action d'annulation.
     */
    public static final int ACTION_CANCEL = 2;
    
    /**
     * Constante pour l'action de sélection de couleur de fond.
     */
    public static final int ACTION_SELECT_COLOR = 3;
    
    /**
     * Constante pour l'action de sélection de couleur de texte.
     */
    public static final int ACTION_SELECT_TEXT_COLOR = 4;
    
    /**
     * La boîte de dialogue associée.
     */
    private ThemeEditorDialog dialogue;
    
    /**
     * L'action à effectuer lors du clic.
     */
    private int action;
    
    /**
     * Constructeur de ThemeEditorDialogListener.
     *
     * @param dialogue la boîte de dialogue associée
     * @param action l'action à effectuer
     */
    public ThemeEditorDialogListener(ThemeEditorDialog dialogue, int action) {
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
                dialogue.dispose();
                break;
            case ACTION_SELECT_COLOR:
                dialogue.onSelectColor();
                break;
            case ACTION_SELECT_TEXT_COLOR:
                dialogue.onSelectTextColor();
                break;
        }
    }
}
