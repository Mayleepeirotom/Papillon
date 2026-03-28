package fr.sarahmaylee.papillon.ui.dialogs;

import java.sql.SQLException;

import javax.swing.JFrame;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.listeners.AddReminderDialogListener;
import fr.sarahmaylee.papillon.utils.UIUtils;
import fr.sarahmaylee.papillon.utils.ValidationUtils;

/**
 * La classe <code>AddReminderDialog</code> représente une boîte de dialogue
 * pour créer un nouveau rappel. Elle hérite de BaseReminderDialog et ajoute
 * la logique spécifique à la création.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see BaseReminderDialog
 */
public class AddReminderDialog extends BaseReminderDialog {
    
    /**
     * Indique si la création du rappel a été confirmée.
     */
    private boolean confirme;
    
    
    /**
     * Constructeur de AddReminderDialog.
     * Initialise la boîte de dialogue pour créer un nouveau rappel.
     *
     * @param parent la fenêtre parente
     * @param serviceRappel le service pour gérer les rappels
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public AddReminderDialog(JFrame parent, ReminderService serviceRappel) throws SQLException {
        super(parent, "Nouveau rappel", serviceRappel);
        this.confirme = false;
    }
    
    
    /**
     * Initialise les composants spécifiques à cette boîte de dialogue.
     * Configure les listeners des boutons.
     *
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    @Override
    protected void initComponentsCustom() throws SQLException {
        this.boutonValider.addActionListener(new AddReminderDialogListener(this, AddReminderDialogListener.ACTION_OK));
        this.boutonAnnuler.addActionListener(new AddReminderDialogListener(this, AddReminderDialogListener.ACTION_CANCEL));
    }
    
    
    /**
     * Méthode appelée lors de la validation du formulaire.
     * Valide les données et crée le nouveau rappel.
     */
    public void onOk() {
        String titre = this.champTitre.getText().trim();
        String contenu = this.zoneContenu.getText();
        
        if (!ValidationUtils.validerTitreEtContenu(titre, contenu, this.labelErreurTitre, this.labelErreurContenu)) {
            this.revalidate();
            this.repaint();
            return;
        }
        
        Theme theme = (Theme) this.groupeTheme.getSelectedItem();
        if (theme == null) {
            UIUtils.afficherErreur(this, "Veuillez sélectionner un thème.");
            return;
        }
        
        try {
            int rang = this.serviceRappel.getNextRank();
            
            Reminder rappel = new Reminder(titre, contenu, theme, rang);
            this.serviceRappel.createReminder(rappel);
            
            this.confirme = true;
            this.dispose();
        } catch (SQLException exception) {
            UIUtils.afficherErreur(this, "Erreur lors de la création du rappel", exception);
        }
    }
    
    
    /**
     * Méthode appelée lors de l'annulation de la création.
     * Marque la création comme non confirmée et ferme la boîte de dialogue.
     */
    @Override
    public void onCancel() {
        this.confirme = false;
        super.onCancel();
    }
    
    
    /**
     * Indique si la création du rappel a été confirmée.
     *
     * @return true si la création a été confirmée, false sinon
     */
    public boolean isConfirmed() {
        return this.confirme;
    }
}
