package fr.sarahmaylee.papillon.ui.dialogs;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.services.ThemeService;
import fr.sarahmaylee.papillon.ui.panels.SettingsAppearancePanel;
import fr.sarahmaylee.papillon.ui.panels.SettingsThemesPanel;
import fr.sarahmaylee.papillon.ui.listeners.SettingsDialogListener;
import fr.sarahmaylee.papillon.ui.listeners.SettingsNavigationListener;
import fr.sarahmaylee.papillon.utils.Settings;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>SettingsDialog</code> représente une boîte de dialogue
 * pour configurer les paramètres de l'application, notamment l'apparence,
 * l'accessibilité, les thèmes et les filtres.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsAppearancePanel
 * @see SettingsThemesPanel
 */
public class SettingsDialog extends JDialog {
    
    /**
     * Service pour gérer les thèmes.
     */
    private ThemeService serviceTheme;
    
    /**
     * Service pour gérer les rappels.
     */
    private ReminderService serviceRappel;
    
    /**
     * Panneau contenant les différents panneaux de configuration.
     */
    private JPanel panelContenu;
    
    /**
     * Layout manager pour changer entre les différents panneaux.
     */
    private CardLayout cardLayout;
    
    /**
     * Bouton pour afficher le panneau d'apparence et d'accessibilité.
     */
    private JButton boutonApparenceEtAccessibilite;
    
    /**
     * Bouton pour afficher le panneau de thèmes et filtres.
     */
    private JButton boutonThemesEtFiltres;
    
    /**
     * Panneau de configuration de l'apparence et de l'accessibilité.
     */
    private SettingsAppearancePanel panelApparence;
    
    /**
     * Panneau de configuration des thèmes et filtres.
     */
    private SettingsThemesPanel panelThemes;
    
    /**
     * Bouton pour valider les modifications.
     */
    private JButton boutonValider;
    
    /**
     * Bouton pour annuler les modifications.
     */
    private JButton boutonAnnuler;
    
    /**
     * Indique si les modifications ont été confirmées.
     */
    private boolean confirme;
    
    
    /**
     * Constructeur de SettingsDialog.
     * Initialise la boîte de dialogue de paramètres.
     *
     * @param parent la fenêtre parente
     * @param serviceRappel le service pour gérer les rappels
     */
    public SettingsDialog(JFrame parent, ReminderService serviceRappel) {
        super(parent, "Paramètres", true);
        this.serviceTheme = new ThemeService();
        this.serviceRappel = serviceRappel;
        this.confirme = false;
        
        initComponents();
        layoutComponents();
        configurerDialogue();
        afficherApparence();
    }
    
    
    /**
     * Initialise tous les composants de la boîte de dialogue.
     */
    private void initComponents() {
        this.boutonApparenceEtAccessibilite = new JButton("Accessibilité et Apparence");
        this.boutonApparenceEtAccessibilite.setPreferredSize(new Dimension(280, 30));
        this.boutonApparenceEtAccessibilite.addActionListener(new SettingsNavigationListener(this, true));
        
        this.boutonThemesEtFiltres = new JButton("Thèmes et Filtres");
        this.boutonThemesEtFiltres.setPreferredSize(new Dimension(280, 30));
        this.boutonThemesEtFiltres.addActionListener(new SettingsNavigationListener(this, false));
        
        this.panelApparence = new SettingsAppearancePanel(this);
        this.panelThemes = null;
        
        this.boutonValider = UIUtils.creerBoutonValider("Valider");
        this.boutonValider.addActionListener(new SettingsDialogListener(this, SettingsDialogListener.ACTION_SAVE));
        
        this.boutonAnnuler = UIUtils.creerBoutonAnnuler("Annuler");
        this.boutonAnnuler.addActionListener(new SettingsDialogListener(this, SettingsDialogListener.ACTION_CANCEL));
    }
    
    
    /**
     * Organise la disposition des composants dans la boîte de dialogue.
     */
    private void layoutComponents() {
        this.setLayout(new BorderLayout());
        
        JPanel panelNavigation = new JPanel();
        panelNavigation.setLayout(new GridLayout(0, 1, 5, 5));
        panelNavigation.add(this.boutonApparenceEtAccessibilite);
        panelNavigation.add(this.boutonThemesEtFiltres);
        
        JPanel conteneurGauche = new JPanel();
        conteneurGauche.setLayout(new BorderLayout());
        conteneurGauche.add(panelNavigation, BorderLayout.NORTH);
        
        JPanel panelPaddingGauche = UIUtils.creerPanelAvecPadding(10);
        panelPaddingGauche.add(conteneurGauche, BorderLayout.CENTER);
        
        JPanel panelSeparateur = new JPanel();
        panelSeparateur.setPreferredSize(new Dimension(1, 0));
        panelSeparateur.setBackground(Color.LIGHT_GRAY);
        panelSeparateur.setOpaque(true);
        
        JPanel gaucheAvecSeparateur = new JPanel();
        gaucheAvecSeparateur.setLayout(new BorderLayout());
        gaucheAvecSeparateur.add(panelPaddingGauche, BorderLayout.CENTER);
        gaucheAvecSeparateur.add(panelSeparateur, BorderLayout.EAST);
        
        this.add(gaucheAvecSeparateur, BorderLayout.WEST);
        
        this.cardLayout = new CardLayout();
        this.panelContenu = new JPanel();
        this.panelContenu.setLayout(this.cardLayout);
        
        JPanel panelPaddingContenu = UIUtils.creerPanelAvecPadding(10);
        panelPaddingContenu.add(this.panelContenu, BorderLayout.CENTER);
        
        this.add(panelPaddingContenu, BorderLayout.CENTER);
        
        JPanel panelBas = UIUtils.creerPanelBoutonsDialog(this.boutonAnnuler, this.boutonValider);
        this.add(panelBas, BorderLayout.SOUTH);
    }
    
    
    /**
     * Change le panneau affiché dans la zone de contenu.
     *
     * @param nouveauPanel le nouveau panneau à afficher
     * @param nomCarte le nom de la carte pour le CardLayout
     */
    private void changerPanel(JPanel nouveauPanel, String nomCarte) {
        Component[] composants = this.panelContenu.getComponents();
        for (Component composant : composants) {
            if (composant == nouveauPanel) {
                this.cardLayout.show(this.panelContenu, nomCarte);
                return;
            }
        }
        this.panelContenu.add(nouveauPanel, nomCarte);
        this.cardLayout.show(this.panelContenu, nomCarte);
    }
    
    
    /**
     * Crée un conteneur avec padding autour d'un panneau.
     *
     * @param panel le panneau à encapsuler
     * @return un panneau conteneur avec padding
     */
    private JPanel creerConteneurAvecPadding(JPanel panel) {
        JPanel padding = UIUtils.creerPanelAvecPadding(10);
        padding.add(panel, BorderLayout.CENTER);
        return padding;
    }
    
    
    /**
     * Affiche le panneau d'apparence et d'accessibilité.
     */
    public void afficherApparence() {
        changerPanel(creerConteneurAvecPadding(this.panelApparence), "apparenceEtAccessibilite");
    }
    
    
    /**
     * Affiche le panneau de thèmes et filtres.
     * Crée le panneau à la demande si nécessaire (lazy loading).
     */
    public void afficherThemes() {
        // Créer le panneau à la demande pour éviter les appels à la BD au démarrage
        if (this.panelThemes == null) {
            this.panelThemes = new SettingsThemesPanel(this, this.serviceTheme);
        } else {
            this.panelThemes.refresh();
        }
        changerPanel(creerConteneurAvecPadding(this.panelThemes), "themesEtFiltres");
    }
    
    
    /**
     * Change la taille de la police selon l'incrément fourni.
     *
     * @param increment l'incrément à ajouter à la taille actuelle
     */
    public void changeFontSize(int increment) {
        int tailleActuelle = this.panelApparence.getSelectedFontSize();
        int nouvelleTaille = tailleActuelle + increment;
        if (nouvelleTaille < 4) nouvelleTaille = 4;
        if (nouvelleTaille > 20) nouvelleTaille = 20;
        this.panelApparence.getFontSizeField().setText(String.valueOf(nouvelleTaille));
    }
    
    
    /**
     * Configure les propriétés de la boîte de dialogue.
     */
    private void configurerDialogue() {
        this.setSize(933, 750);
        this.setMinimumSize(new Dimension(800, 650));
        this.setLocationRelativeTo(null);
        this.setResizable(true);
    }
    
    
    /**
     * Méthode appelée lors de la validation des paramètres.
     * Sauvegarde tous les paramètres modifiés.
     */
    public void onOk() {
        Settings parametres = Settings.getInstance();
        
        String nomPolice = this.panelApparence.getSelectedFontName();
        int taillePolice = this.panelApparence.getSelectedFontSize();
        parametres.setFont(new Font(nomPolice, Font.PLAIN, taillePolice));
        parametres.saveFontName(nomPolice);
        
        String codeSelectionne = this.panelApparence.getSelectedAccessibilityMode();
        parametres.setAccessibilityMode(codeSelectionne);
        
        parametres.saveSettings();
        this.confirme = true;
        this.dispose();
    }
    
    
    /**
     * Méthode appelée lors de l'annulation des modifications.
     * Ferme la boîte de dialogue sans sauvegarder.
     */
    public void onCancel() {
        this.confirme = false;
        this.dispose();
    }
    
    
    /**
     * Gère une opération sur un thème (création ou modification).
     *
     * @param theme le thème à créer ou modifier (null pour création)
     * @param estCreation true si c'est une création, false si c'est une modification
     */
    private void gererThemeOperation(Theme theme, boolean estCreation) {
        ThemeEditorDialog dialogue = new ThemeEditorDialog((JFrame) getOwner(), theme);
        dialogue.setVisible(true);
        if (dialogue.isConfirmed()) {
            try {
                if (estCreation) {
                    this.serviceTheme.createTheme(dialogue.getTheme());
                } else {
                    this.serviceTheme.updateTheme(dialogue.getTheme());
                }
                afficherThemes();
            } catch (IllegalArgumentException | SQLException exception) {
                UIUtils.afficherErreur(this, exception.getMessage());
            }
        }
    }
    
    
    /**
     * Méthode appelée pour créer un nouveau thème.
     */
    public void onAddTheme() {
        gererThemeOperation(null, true);
    }
    
    
    /**
     * Méthode appelée pour modifier un thème existant.
     *
     * @param theme le thème à modifier
     */
    public void editTheme(Theme theme) {
        gererThemeOperation(theme, false);
    }
    
    
    /**
     * Méthode appelée pour supprimer un thème.
     * Gère les cas où le thème est utilisé par des rappels.
     *
     * @param theme le thème à supprimer
     */
    public void deleteTheme(Theme theme) {
        try {
            boolean themeUtilise = this.serviceRappel.isThemeUsed(theme.getId());
            
            if (themeUtilise) {
                String[] options = {"Supprimer les rappels", "Supprimer seulement le thème"};
                int choix = JOptionPane.showOptionDialog(
                        this,
                        "Ce thème est utilisé par certains rappels.\nQue souhaitez-vous faire ?",
                        "Supprimer le thème",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
                
                if (choix == JOptionPane.CLOSED_OPTION) {
                    return;
                }
                
                String messageConfirmation;
                if (choix == JOptionPane.YES_OPTION) {
                    messageConfirmation = "Êtes-vous sûr de vouloir supprimer ce thème et tous les rappels qui l'utilisent ?";
                } else {
                    messageConfirmation = "Le thème sera supprimé et les rappels qui l'utilisent recevront un thème neutre (blanc avec texte noir).\nÊtes-vous sûr ?";
                }
                
                if (UIUtils.demanderConfirmation(this, messageConfirmation, "Confirmer la suppression")) {
                    if (choix == JOptionPane.YES_OPTION) {
                        this.serviceRappel.deleteRemindersByTheme(theme.getId());
                    } else {
                        this.serviceRappel.removeThemeFromReminders(theme.getId());
                    }
                    this.serviceTheme.deleteTheme(theme.getId());
                    this.confirme = true;
                    afficherThemes();
                }
            } else {
                if (UIUtils.demanderConfirmation(this, "Êtes-vous sûr de vouloir supprimer ce thème ?", "Confirmer la suppression")) {
                    this.serviceTheme.deleteTheme(theme.getId());
                    this.confirme = true;
                    afficherThemes();
                }
            }
        } catch (SQLException exception) {
            UIUtils.afficherErreur(this, "Erreur : " + exception.getMessage());
        }
    }
    
    
    /**
     * Met à jour le filtre de thème selon la sélection.
     *
     * @param idTheme l'identifiant du thème
     * @param estSelectionne true si le thème doit être inclus dans le filtre, false sinon
     */
    public void mettreAJourFiltreTheme(int idTheme, boolean estSelectionne) {
        Settings parametres = Settings.getInstance();
        int[] themesFiltres = parametres.getFilteredThemeIds();
        boolean dejaPresent = false;
        for (int id : themesFiltres) {
            if (id == idTheme) {
                dejaPresent = true;
                break;
            }
        }
        
        if (estSelectionne && !dejaPresent) {
            int[] nouveauxFiltres = new int[themesFiltres.length + 1];
            System.arraycopy(themesFiltres, 0, nouveauxFiltres, 0, themesFiltres.length);
            nouveauxFiltres[themesFiltres.length] = idTheme;
            parametres.setFilteredThemeIds(nouveauxFiltres);
        } else if (!estSelectionne && dejaPresent) {
            int[] nouveauxFiltres = new int[themesFiltres.length - 1];
            int index = 0;
            for (int id : themesFiltres) {
                if (id != idTheme) {
                    nouveauxFiltres[index++] = id;
                }
            }
            parametres.setFilteredThemeIds(nouveauxFiltres);
        }
    }
    
    
    /**
     * Indique si les modifications ont été confirmées.
     *
     * @return true si les modifications ont été confirmées, false sinon
     */
    public boolean isConfirmed() {
        return this.confirme;
    }
}
