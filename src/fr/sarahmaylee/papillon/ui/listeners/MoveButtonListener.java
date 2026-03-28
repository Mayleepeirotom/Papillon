package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.windows.MainWindow;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>MoveButtonListener</code> gère les événements de clic
 * sur les boutons de déplacement (monter/descendre) d'une carte de rappel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 * @see MainWindow
 */
public class MoveButtonListener implements ActionListener {
    
    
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
     * Indique si le déplacement est vers le haut (true) ou vers le bas (false).
     */
    private boolean monter;
    
    
    /**
     * Constructeur de MoveButtonListener.
     *
     * @param carte la carte de rappel associée
     * @param fenetrePrincipale la fenêtre principale de l'application
     * @param serviceRappel le service pour gérer les rappels
     * @param monter true pour déplacer vers le haut, false pour descendre
     */
    public MoveButtonListener(ReminderCard carte, MainWindow fenetrePrincipale, ReminderService serviceRappel, boolean monter) {
        this.carte = carte;
        this.fenetrePrincipale = fenetrePrincipale;
        this.serviceRappel = serviceRappel;
        this.monter = monter;
    }
    
    
    /**
     * Traite l'événement de clic sur le bouton de déplacement.
     * Déplace le rappel vers le haut ou vers le bas selon la direction.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        try {
            int idRappel = this.carte.getReminder().getId();
            int rangActuel = this.carte.getReminder().getRank();
            
            int idVoisinVisible = this.fenetrePrincipale.getReminderListPanel().trouverVoisinVisible(idRappel, this.monter);
            
            if (idVoisinVisible == -1) {
                return;
            }
            
            // Trouver le rang du voisin visible depuis la carte (pas depuis la base)
            ReminderCard carteVoisin = this.fenetrePrincipale.getReminderListPanel().trouverCarteParId(idVoisinVisible);
            if (carteVoisin == null) {
                return;
            }
            int rangVoisin = carteVoisin.getReminder().getRank();
            
            // Échanger les rangs en base de données
            this.serviceRappel.getReminderDAO().echangerRangs(idRappel, rangActuel, idVoisinVisible, rangVoisin);
            
            // Mettre à jour les rangs dans les objets Reminder pour refléter l'échange dans la bd
            this.carte.getReminder().setRank(rangVoisin);
            carteVoisin.getReminder().setRank(rangActuel);
            
            // Échanger visuellement les deux cartes (sans toucher aux rangs)
            this.fenetrePrincipale.echangerCartes(idRappel, idVoisinVisible);
        } catch (SQLException exception) {
            UIUtils.afficherErreur(this.fenetrePrincipale, "Erreur lors du déplacement du rappel", exception);
        }
    }
}
