package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.windows.MainWindow;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>DeleteButtonListener</code> gère les événements de clic
 * sur le bouton de suppression d'une carte de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 * @see MainWindow
 */
public class DeleteButtonListener implements ActionListener {
    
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
     * Constructeur de DeleteButtonListener.
     *
     * @param carte la carte de rappel associée
     * @param fenetrePrincipale la fenêtre principale de l'application
     * @param serviceRappel le service pour gérer les rappels
     */
    public DeleteButtonListener(ReminderCard carte, MainWindow fenetrePrincipale, ReminderService serviceRappel) {
        this.carte = carte;
        this.fenetrePrincipale = fenetrePrincipale;
        this.serviceRappel = serviceRappel;
    }
    
    
    /**
     * Traite l'événement de clic sur le bouton de suppression.
     * Demande confirmation puis supprime le rappel.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        if (UIUtils.demanderConfirmation(this.fenetrePrincipale,
            "Voulez-vous vraiment supprimer ce rappel ?",
            "Confirmation")) {
            try {
                this.serviceRappel.deleteReminder(this.carte.getReminder().getId());
                this.fenetrePrincipale.refreshReminders();
            } catch (SQLException exception) {
                UIUtils.afficherErreur(this.fenetrePrincipale, "Erreur lors de la suppression du rappel", exception);
            }
        }
    }
}
