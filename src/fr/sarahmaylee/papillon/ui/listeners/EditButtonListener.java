package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.dialogs.EditReminderDialog;
import fr.sarahmaylee.papillon.ui.windows.MainWindow;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>EditButtonListener</code> gère les événements de clic
 * sur le bouton de modification d'une carte de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 * @see EditReminderDialog
 */
public class EditButtonListener implements ActionListener {
    
    /**
     * La carte de rappel associée.
     */
    private ReminderCard carte;
    
    /**
     * La fenêtre principale de l'application.
     */
    private MainWindow fenetrePrincipale;
    
    /**
     * Service pour gérer les rappels.
     */
    private ReminderService serviceRappel;
    
    
    /**
     * Constructeur de EditButtonListener.
     *
     * @param carte la carte de rappel associée
     * @param fenetrePrincipale la fenêtre principale de l'application
     * @param serviceRappel le service pour gérer les rappels
     */
    public EditButtonListener(ReminderCard carte, MainWindow fenetrePrincipale, ReminderService serviceRappel) {
        this.carte = carte;
        this.fenetrePrincipale = fenetrePrincipale;
        this.serviceRappel = serviceRappel;
    }
    
    
    /**
     * Traite l'événement de clic sur le bouton de modification.
     * Ouvre la boîte de dialogue d'édition et rafraîchit la carte si nécessaire.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        try {
            EditReminderDialog dialogue = new EditReminderDialog(
                this.fenetrePrincipale,
                this.serviceRappel,
                this.carte.getReminder());
            dialogue.setVisible(true);
            
            if (dialogue.isSaved()) {
                this.carte.refresh();
            }
        } catch (SQLException exception) {
            UIUtils.afficherErreur(this.fenetrePrincipale, "Erreur lors de l'ouverture du dialogue d'édition", exception);
        }
    }
}
