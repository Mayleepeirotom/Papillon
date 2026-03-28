package fr.sarahmaylee.papillon.ui.dialogs;

import java.sql.SQLException;

import javax.swing.JFrame;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.listeners.EditReminderDialogListener;
import fr.sarahmaylee.papillon.utils.UIUtils;
import fr.sarahmaylee.papillon.utils.ValidationUtils;

/**
 * La classe <code>EditReminderDialog</code> représente une boîte de dialogue
 * pour modifier un rappel existant. Elle hérite de BaseReminderDialog et ajoute
 * la logique spécifique à la modification.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see BaseReminderDialog
 */
public class EditReminderDialog extends BaseReminderDialog {
    
    /**
     * Le rappel à modifier.
     */
    private Reminder rappel;
    
    /**
     * Indique si la modification a été sauvegardée.
     */
    private boolean sauvegarde;
    
    
    /**
     * Constructeur de EditReminderDialog.
     * Initialise la boîte de dialogue pour modifier un rappel existant.
     *
     * @param parent la fenêtre parente
     * @param serviceRappel le service pour gérer les rappels
     * @param rappel le rappel à modifier
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public EditReminderDialog(JFrame parent, ReminderService serviceRappel, Reminder rappel) throws SQLException {
        super(parent, "Modifier le rappel", serviceRappel);
        this.rappel = rappel;
        this.sauvegarde = false;
        
        prefillFields();
    }
    
    
    /**
     * Initialise les composants spécifiques à cette boîte de dialogue.
     * Configure les listeners des boutons.
     *
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    @Override
    protected void initComponentsCustom() throws SQLException {
        this.boutonValider.addActionListener(new EditReminderDialogListener(this, EditReminderDialogListener.ACTION_SAVE));
        this.boutonAnnuler.addActionListener(new EditReminderDialogListener(this, EditReminderDialogListener.ACTION_CANCEL));
    }
    
    
    /**
     * Préremplit les champs du formulaire avec les valeurs du rappel à modifier.
     */
    private void prefillFields() {
        this.champTitre.setText(this.rappel.getTitle());
        this.zoneContenu.setText(this.rappel.getContent());
        this.zoneContenu.setRows(4);
        
        if (this.rappel.getTheme() != null) {
            this.groupeTheme.setSelectedItem(this.rappel.getTheme());
        } else {
            // Si le rappel n'a pas de thème, sélectionner le premier thème disponible
            this.groupeTheme.setSelectedIndex(0);
        }
    }
    
    
    /**
     * Méthode appelée lors de la sauvegarde des modifications.
     * Valide les données et met à jour le rappel.
     */
    public void onSave() {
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
            this.rappel.setTitle(titre);
            this.rappel.setContent(contenu);
            this.rappel.setTheme(theme);
            
            this.serviceRappel.updateReminder(this.rappel);
            
            this.sauvegarde = true;
            this.dispose();
        } catch (SQLException exception) {
            UIUtils.afficherErreur(this, "Erreur lors de la sauvegarde", exception);
        }
    }
    
    
    /**
     * Méthode appelée lors de l'annulation de la modification.
     * Marque la modification comme non sauvegardée et ferme la boîte de dialogue.
     */
    @Override
    public void onCancel() {
        this.sauvegarde = false;
        super.onCancel();
    }
    
    
    /**
     * Indique si la modification a été sauvegardée.
     *
     * @return true si la modification a été sauvegardée, false sinon
     */
    public boolean isSaved() {
        return this.sauvegarde;
    }
}
