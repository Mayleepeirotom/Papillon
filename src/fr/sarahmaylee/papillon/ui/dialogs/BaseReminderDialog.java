package fr.sarahmaylee.papillon.ui.dialogs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.services.ThemeService;
import fr.sarahmaylee.papillon.ui.components.RadioButtonGroup;
import fr.sarahmaylee.papillon.ui.components.ZoneContenuAvecLimiteLignes;
import fr.sarahmaylee.papillon.config.ApplicationConfig;
import fr.sarahmaylee.papillon.utils.Settings;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>BaseReminderDialog</code> est une classe abstraite de base
 * pour les boîtes de dialogue de création et modification de rappels.
 * Elle fournit les composants communs et la disposition de base.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see AddReminderDialog
 * @see EditReminderDialog
 */
public abstract class BaseReminderDialog extends JDialog {
    
    /**
     * Service pour gérer les rappels.
     */
    protected ReminderService serviceRappel;
    
    /**
     * Service pour gérer les thèmes.
     */
    protected ThemeService serviceTheme;
    
    /**
     * Champ de texte pour saisir le titre du rappel.
     */
    protected JTextField champTitre;
    
    /**
     * Zone de texte pour saisir le contenu du rappel.
     */
    protected JTextArea zoneContenu;
    
    /**
     * Groupe de boutons radio pour sélectionner le thème.
     */
    protected RadioButtonGroup groupeTheme;
    
    /**
     * Zone de texte pour afficher les erreurs de validation du titre.
     */
    protected JTextArea labelErreurTitre;
    
    /**
     * Zone de texte pour afficher les erreurs de validation du contenu.
     */
    protected JTextArea labelErreurContenu;
    
    /**
     * Bouton pour valider les modifications.
     */
    protected JButton boutonValider;
    
    /**
     * Bouton pour annuler les modifications.
     */
    protected JButton boutonAnnuler;
    
    /**
     * Constructeur de BaseReminderDialog.
     * Initialise les composants et configure la boîte de dialogue.
     *
     * @param parent la fenêtre parente
     * @param titre le titre de la boîte de dialogue
     * @param serviceRappel le service pour gérer les rappels
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    protected BaseReminderDialog(JFrame parent, String titre, ReminderService serviceRappel) throws SQLException {
        super(parent, titre, true);
        this.serviceRappel = serviceRappel;
        this.serviceTheme = new ThemeService();
        
        initComponents();
        layoutComponents();
        configurerDialogue();
    }
    
    
    /**
     * Initialise tous les composants de la boîte de dialogue.
     *
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    protected void initComponents() throws SQLException {
        this.champTitre = new JTextField();
        this.champTitre.setFont(Settings.getInstance().getFont());
        this.champTitre.setPreferredSize(new Dimension(300, 30));
        
        this.zoneContenu = new ZoneContenuAvecLimiteLignes();
        this.zoneContenu.setFont(Settings.getInstance().getFont());
        this.zoneContenu.setRows(ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU);
        this.zoneContenu.setLineWrap(true);
        this.zoneContenu.setWrapStyleWord(true);
        
        Theme[] themes = this.serviceTheme.getAllThemes();
        this.groupeTheme = new RadioButtonGroup();
        
        for (Theme theme : themes) {
            this.groupeTheme.addTheme(theme);
        }
        
        this.labelErreurTitre = new JTextArea("");
        this.labelErreurTitre.setForeground(Color.RED);
        this.labelErreurTitre.setEditable(false);
        this.labelErreurTitre.setFocusable(false);
        this.labelErreurTitre.setOpaque(false);
        this.labelErreurTitre.setLineWrap(true);
        this.labelErreurTitre.setWrapStyleWord(true);
        this.labelErreurTitre.setFont(Settings.getInstance().getFont());
        this.labelErreurTitre.setVisible(false);
        
        this.labelErreurContenu = new JTextArea("");
        this.labelErreurContenu.setForeground(Color.RED);
        this.labelErreurContenu.setEditable(false);
        this.labelErreurContenu.setFocusable(false);
        this.labelErreurContenu.setOpaque(false);
        this.labelErreurContenu.setLineWrap(true);
        this.labelErreurContenu.setWrapStyleWord(true);
        this.labelErreurContenu.setFont(Settings.getInstance().getFont());
        this.labelErreurContenu.setVisible(false);
        
        this.boutonValider = UIUtils.creerBoutonValider("Valider");
        this.boutonAnnuler = UIUtils.creerBoutonAnnuler("Annuler");
        
        initComponentsCustom();
    }
    
    
    /**
     * Méthode abstraite pour initialiser les composants spécifiques
     * aux classes dérivées.
     *
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    protected void initComponentsCustom() throws SQLException {
    }
    
    
    /**
     * Organise la disposition des composants dans la boîte de dialogue.
     */
    protected void layoutComponents() {
        JPanel panelExterne = new JPanel();
        panelExterne.setLayout(new BorderLayout());
        
        JPanel panelPadding = UIUtils.creerPanelAvecPadding(10);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        JLabel labelTitre = new JLabel("Titre :");
        labelTitre.setFont(Settings.getInstance().getFont());
        panelPrincipal.add(labelTitre, c);
        
        c.gridx = 1;
        c.gridy = 0;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        panelPrincipal.add(this.champTitre, c);
        
        c.gridx = 1;
        c.gridy = 1;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        c.insets = new Insets(0, 5, 10, 5);
        panelPrincipal.add(this.labelErreurTitre, c);
        
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 5, 5);
        JLabel labelContenu = new JLabel("Contenu :");
        labelContenu.setFont(Settings.getInstance().getFont());
        panelPrincipal.add(labelContenu, c);
        
        c.gridx = 1;
        c.gridy = 2;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;
        panelPrincipal.add(this.zoneContenu, c);
        
        c.gridx = 1;
        c.gridy = 3;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        c.insets = new Insets(0, 5, 10, 5);
        panelPrincipal.add(this.labelErreurContenu, c);
        
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 5, 5);
        JLabel labelTheme = new JLabel("Thème :");
        labelTheme.setFont(Settings.getInstance().getFont());
        panelPrincipal.add(labelTheme, c);
        
        c.gridx = 1;
        c.gridy = 4;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        panelPrincipal.add(this.groupeTheme, c);
        
        panelPadding.add(panelPrincipal, BorderLayout.CENTER);
        panelExterne.add(panelPadding, BorderLayout.CENTER);
        
        JPanel panelBoutons = UIUtils.creerPanelBoutonsDialog(this.boutonAnnuler, this.boutonValider);
        
        this.setLayout(new BorderLayout());
        this.add(panelExterne, BorderLayout.CENTER);
        this.add(panelBoutons, BorderLayout.SOUTH);
    }
    
    
    /**
     * Configure les propriétés de la boîte de dialogue.
     */
    protected void configurerDialogue() {
        this.setSize(900, 400);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }
    
    
    /**
     * Crée un rappel à partir des champs du formulaire.
     *
     * @return un nouveau rappel avec les valeurs saisies
     */
    protected Reminder createReminderFromFields() {
        String titre = this.champTitre.getText().trim();
        String contenu = this.zoneContenu.getText();
        Theme theme = (Theme) this.groupeTheme.getSelectedItem();
        return new Reminder(titre, contenu, theme, 0);
    }
    
    
    /**
     * Méthode appelée lors de l'annulation de la boîte de dialogue.
     * Ferme la boîte de dialogue.
     */
    public void onCancel() {
        this.dispose();
    }
}
