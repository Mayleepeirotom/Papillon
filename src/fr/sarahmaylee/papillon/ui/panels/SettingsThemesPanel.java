package fr.sarahmaylee.papillon.ui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ThemeService;
import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;
import fr.sarahmaylee.papillon.ui.listeners.FilterThemeMouseListener;
import fr.sarahmaylee.papillon.ui.listeners.SettingsDialogListener;
import fr.sarahmaylee.papillon.ui.listeners.ThemeActionListener;
import fr.sarahmaylee.papillon.utils.Settings;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>SettingsThemesPanel</code> représente le panneau
 * de configuration des thèmes et filtres dans les paramètres.
 * Il permet de gérer les thèmes (création, modification, suppression)
 * et de configurer les filtres par couleur.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 * @see Theme
 */
public class SettingsThemesPanel extends JPanel {
    
    /**
     * La boîte de dialogue de paramètres parente.
     */
    private SettingsDialog parentDialog;
    
    /**
     * Service pour gérer les thèmes.
     */
    private ThemeService serviceTheme;
    
    /**
     * Panneau contenant la liste des thèmes.
     */
    private JPanel panelListeThemes;
    
    /**
     * Panneau contenant les filtres de thèmes.
     */
    private JPanel panelFiltresThemes;
    
    /**
     * Bouton pour ajouter un nouveau thème.
     */
    private JButton boutonAjouter;
    
    
    /**
     * Constructeur de SettingsThemesPanel.
     * Initialise les composants et charge les thèmes et filtres.
     *
     * @param parentDialog la boîte de dialogue de paramètres parente
     * @param serviceTheme le service pour gérer les thèmes
     */
    public SettingsThemesPanel(SettingsDialog parentDialog, ThemeService serviceTheme) {
        this.parentDialog = parentDialog;
        this.serviceTheme = serviceTheme;
        
        initComponents();
        layoutComponents();
        chargerThemes();
        chargerFiltres();
    }
    
    
    /**
     * Initialise tous les composants du panneau.
     */
    private void initComponents() {
        this.panelListeThemes = new JPanel();
        this.panelListeThemes.setLayout(new FlowLayout(FlowLayout.LEFT, 40, 0));
        
        this.panelFiltresThemes = new JPanel();
        this.panelFiltresThemes.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        
        this.boutonAjouter = new JButton("Nouveau thème");
        this.boutonAjouter.addActionListener(new SettingsDialogListener(this.parentDialog, SettingsDialogListener.ACTION_ADD_THEME));
    }
    
    
    /**
     * Organise la disposition des composants dans le panneau.
     */
    private void layoutComponents() {
        this.setLayout(new BorderLayout(0, 10));
        
        JPanel panelTitre = new JPanel();
        panelTitre.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel titre = new JLabel("Thèmes et Filtres");
        titre.setFont(titre.getFont().deriveFont(Font.BOLD, 20f));
        panelTitre.add(titre);
        this.add(panelTitre, BorderLayout.NORTH);
        
        JPanel panelContenu = new JPanel();
        panelContenu.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.NORTHWEST;
        
        JPanel panelTitreThemes = new JPanel();
        panelTitreThemes.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JLabel titreThemes = new JLabel("Gestion des thèmes");
        titreThemes.setFont(titreThemes.getFont().deriveFont(Font.BOLD, 14f));
        panelTitreThemes.add(titreThemes);
        panelTitreThemes.add(this.boutonAjouter);
        
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 15, 5);
        panelContenu.add(panelTitreThemes, c);
        
        JPanel conteneurListe = new JPanel();
        conteneurListe.setLayout(new BorderLayout());
        conteneurListe.add(this.panelListeThemes, BorderLayout.CENTER);
        
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;
        c.insets = new Insets(5, 5, 15, 5);
        panelContenu.add(conteneurListe, c);
        
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 15, 5);
        JLabel titreFiltres = new JLabel("Filtres par couleur");
        titreFiltres.setFont(titreFiltres.getFont().deriveFont(Font.BOLD, 14f));
        panelContenu.add(titreFiltres, c);
        
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 5, 5);
        JLabel labelFiltres = new JLabel("Afficher les rappels :");
        labelFiltres.setPreferredSize(new Dimension(150, 20));
        panelContenu.add(labelFiltres, c);
        
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;
        c.insets = new Insets(5, 5, 5, 5);
        panelContenu.add(this.panelFiltresThemes, c);
        
        JPanel conteneur = new JPanel();
        conteneur.setLayout(new BorderLayout());
        conteneur.add(panelContenu, BorderLayout.CENTER);
        
        JPanel padding = UIUtils.creerPanelAvecPadding(10);
        padding.add(conteneur, BorderLayout.CENTER);
        
        this.add(padding, BorderLayout.CENTER);
    }
    
    
    /**
     * Charge et affiche tous les thèmes dans le panneau de liste.
     */
    private void chargerThemes() {
        this.panelListeThemes.removeAll();
        try {
            Theme[] themes = this.serviceTheme.getAllThemes();
            
            int nombreColonnes = 3;
            int nombreLignesParColonne = 7;
            
            JPanel[] colonnes = new JPanel[nombreColonnes];
            for (int i = 0; i < nombreColonnes; i++) {
                colonnes[i] = new JPanel();
                colonnes[i].setLayout(new GridLayout(nombreLignesParColonne, 1, 0, 5));
                colonnes[i].setOpaque(false);
                this.panelListeThemes.add(colonnes[i]);
            }
            
            int indexTheme = 0;
            for (int colonne = 0; colonne < nombreColonnes && indexTheme < themes.length; colonne++) {
                for (int ligne = 0; ligne < nombreLignesParColonne && indexTheme < themes.length; ligne++) {
                    Theme theme = themes[indexTheme];
                    JPanel lignePanel = new JPanel();
                    lignePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
                    lignePanel.setOpaque(false);
                    
                    JPanel carreTheme = UIUtils.creerCarreTheme(theme);
                    lignePanel.add(carreTheme);
                    
                    JButton boutonModifier = UIUtils.creerBoutonImage("ressources/img/BoutonEditClear.png");
                    boutonModifier.addActionListener(new ThemeActionListener(this.parentDialog, theme, true));
                    lignePanel.add(boutonModifier);
                    
                    JButton boutonSupprimer = UIUtils.creerBoutonImage("ressources/img/BinClear.png");
                    boutonSupprimer.addActionListener(new ThemeActionListener(this.parentDialog, theme, false));
                    lignePanel.add(boutonSupprimer);
                    
                    colonnes[colonne].add(lignePanel);
                    indexTheme++;
                }
                
                while (colonnes[colonne].getComponentCount() < nombreLignesParColonne) {
                    JPanel ligneVide = new JPanel();
                    ligneVide.setOpaque(false);
                    colonnes[colonne].add(ligneVide);
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
        this.panelListeThemes.revalidate();
        this.panelListeThemes.repaint();
    }
    
    
    /**
     * Charge et affiche tous les filtres de thèmes dans le panneau de filtres.
     */
    private void chargerFiltres() {
        this.panelFiltresThemes.removeAll();
        try {
            Settings parametres = Settings.getInstance();
            int[] themesFiltres = parametres.getFilteredThemeIds();
            
            Theme[] themes = this.serviceTheme.getAllThemes();
            
            for (Theme theme : themes) {
                boolean estFiltre = false;
                for (int idFiltre : themesFiltres) {
                    if (theme.getId() == idFiltre) {
                        estFiltre = true;
                        break;
                    }
                }
                
                JPanel carreTheme = UIUtils.creerCarreTheme(theme);
                
                if (estFiltre) {
                    carreTheme.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(50, 200, 50), 2));
                } else {
                    carreTheme.setBorder(javax.swing.BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                }
                
                carreTheme.addMouseListener(new FilterThemeMouseListener(this.parentDialog, theme, carreTheme));
                
                this.panelFiltresThemes.add(carreTheme);
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
        this.panelFiltresThemes.revalidate();
        this.panelFiltresThemes.repaint();
    }
    
    
    /**
     * Rafraîchit l'affichage des thèmes et des filtres.
     */
    public void refresh() {
        chargerThemes();
        chargerFiltres();
    }
}
