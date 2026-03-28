package fr.sarahmaylee.papillon.ui.dialogs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.listeners.ThemeEditorDialogListener;
import fr.sarahmaylee.papillon.ui.listeners.ThemePaletteListener;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>ThemeEditorDialog</code> représente une boîte de dialogue
 * pour créer ou modifier un thème. Elle permet de sélectionner les couleurs
 * de fond et de texte via des palettes et affiche un aperçu en temps réel.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Theme
 * @see ReminderCard
 */
public class ThemeEditorDialog extends JDialog {
    
    /**
     * Carte de rappel fictive pour l'aperçu en temps réel.
     */
    private ReminderCard apercuRappel;
    
    /**
     * Rappel fictif utilisé pour l'aperçu.
     */
    private Reminder rappelFictif;
    
    /**
     * Thème fictif utilisé pour l'aperçu.
     */
    private Theme themeFictif;
    
    /**
     * Couleur de fond sélectionnée.
     */
    private Color couleurSelectionnee;
    
    /**
     * Couleur de texte sélectionnée.
     */
    private Color couleurTexteSelectionnee;
    
    /**
     * Le thème en cours de création ou modification.
     */
    private Theme theme;
    
    /**
     * Indique si la création/modification a été confirmée.
     */
    private boolean confirme;
    
    /**
     * Panneau contenant la palette de couleurs pour le fond.
     */
    private JPanel panelPaletteFond;
    
    /**
     * Panneau contenant la palette de couleurs pour le texte.
     */
    private JPanel panelPaletteTexte;
    
    /**
     * Palette de couleurs disponibles pour la sélection.
     * Couleurs vives qui contrastent bien avec le blanc.
     */
    private static final Color[] PALETTE = {
        Color.WHITE, 
        Color.BLACK, 
        new Color(255, 50, 50),   // Rouge 
        new Color(50, 200, 50),   // Vert 
        new Color(50, 150, 255),  // Bleu
        new Color(255, 200, 0),   // Jaune 
        new Color(150, 50, 255)   // Violet 
        };
    
    /**
     * Constructeur de ThemeEditorDialog.
     * Initialise la boîte de dialogue pour créer ou modifier un thème.
     *
     * @param parent la fenêtre parente
     * @param theme le thème à modifier (null pour création)
     */
    public ThemeEditorDialog(JFrame parent, Theme theme) {
        super(parent, theme == null ? "Nouveau thème" : "Modifier le thème", true);
        this.theme = theme;
        this.confirme = false;
        
        if (theme != null) {
            this.couleurSelectionnee = theme.getColor();
            this.couleurTexteSelectionnee = theme.getTextColor();
        } else {
            this.couleurSelectionnee = Color.WHITE;
            this.couleurTexteSelectionnee = Color.BLACK;
        }
        
        initComponents();
        layoutComponents();
        
        mettreAJourApercus();
        
        this.pack();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }
    
    /**
     * Initialise tous les composants de la boîte de dialogue.
     */
    private void initComponents() {
        this.themeFictif = new Theme(this.couleurSelectionnee, this.couleurTexteSelectionnee);
        this.rappelFictif = new Reminder("Exemple de titre", "", this.themeFictif, 0);
        this.apercuRappel = new ReminderCard(this.rappelFictif);
    }
    
    /**
     * Organise la disposition des composants dans la boîte de dialogue.
     */
    private void layoutComponents() {
        JPanel panelFormulaireExterne = new JPanel();
        panelFormulaireExterne.setLayout(new BorderLayout());
        panelFormulaireExterne.setOpaque(false);
        
        JPanel panelPaddingFormulaire = UIUtils.creerPanelAvecPadding(10);
        panelFormulaireExterne.add(panelPaddingFormulaire, BorderLayout.CENTER);
        
        JPanel panelFormulaire = new JPanel();
        panelFormulaire.setLayout(new GridLayout(2, 1, 10, 10));
        panelPaddingFormulaire.add(panelFormulaire, BorderLayout.CENTER);
        
        this.panelPaletteFond = creerPanelPalette("BG");
        panelFormulaire.add(creerLignePalette("Fond :", this.panelPaletteFond));
        
        this.panelPaletteTexte = creerPanelPalette("TEXT");
        panelFormulaire.add(creerLignePalette("Texte :", this.panelPaletteTexte));
        
        JPanel panelApercuExterne = new JPanel();
        panelApercuExterne.setLayout(new BorderLayout());
        panelApercuExterne.setPreferredSize(new Dimension(250, 0)); 
        
        JLabel titreApercu = new JLabel("Aperçu en temps réel");
        titreApercu.setHorizontalAlignment(JLabel.CENTER);
        titreApercu.setFont(titreApercu.getFont().deriveFont(Font.BOLD));
        panelApercuExterne.add(titreApercu, BorderLayout.NORTH);
        
        JPanel bordureApercu = new JPanel();
        bordureApercu.setLayout(new BorderLayout());
        bordureApercu.setBackground(new Color(200, 200, 200));
        bordureApercu.setOpaque(true);
        
        JPanel paddingApercu = new JPanel();
        paddingApercu.setLayout(new BorderLayout());
        paddingApercu.setOpaque(false);
        
        JPanel paddingNordApercu = new JPanel();
        paddingNordApercu.setPreferredSize(new Dimension(0, 2));
        paddingNordApercu.setOpaque(false);
        
        JPanel paddingSudApercu = new JPanel();
        paddingSudApercu.setPreferredSize(new Dimension(0, 2));
        paddingSudApercu.setOpaque(false);
        
        JPanel paddingEstApercu = new JPanel();
        paddingEstApercu.setPreferredSize(new Dimension(2, 0));
        paddingEstApercu.setOpaque(false);
        
        JPanel paddingOuestApercu = new JPanel();
        paddingOuestApercu.setPreferredSize(new Dimension(2, 0));
        paddingOuestApercu.setOpaque(false);
        
        paddingApercu.add(paddingNordApercu, BorderLayout.NORTH);
        paddingApercu.add(paddingSudApercu, BorderLayout.SOUTH);
        paddingApercu.add(paddingEstApercu, BorderLayout.EAST);
        paddingApercu.add(paddingOuestApercu, BorderLayout.WEST);
        
        JPanel conteneurCarte = new JPanel();
        conteneurCarte.setLayout(new BorderLayout());
        conteneurCarte.add(this.apercuRappel, BorderLayout.CENTER);
        
        JScrollPane scrollPane = new JScrollPane(conteneurCarte);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        paddingApercu.add(scrollPane, BorderLayout.CENTER);
        
        bordureApercu.add(paddingApercu, BorderLayout.CENTER);
        bordureApercu.setPreferredSize(new Dimension(250, 400));
        bordureApercu.setMaximumSize(new Dimension(250, 400));
        
        panelApercuExterne.add(bordureApercu, BorderLayout.CENTER);
        
        JPanel panelCentre = new JPanel();
        panelCentre.setLayout(new BorderLayout());
        panelCentre.add(panelFormulaireExterne, BorderLayout.CENTER);
        panelCentre.add(panelApercuExterne, BorderLayout.EAST);
        
        JButton boutonAnnuler = UIUtils.creerBoutonAnnuler("Annuler");
        boutonAnnuler.addActionListener(new ThemeEditorDialogListener(this, ThemeEditorDialogListener.ACTION_CANCEL));
        
        JButton boutonEnregistrer = UIUtils.creerBoutonValider("Enregistrer");
        boutonEnregistrer.setBackground(new Color(33, 150, 243)); // Bleu
        boutonEnregistrer.addActionListener(new ThemeEditorDialogListener(this, ThemeEditorDialogListener.ACTION_SAVE));
        
        JPanel panelBoutons = UIUtils.creerPanelBoutonsDialog(boutonAnnuler, boutonEnregistrer);
        
        this.setLayout(new BorderLayout());
        this.add(panelCentre, BorderLayout.CENTER);
        this.add(panelBoutons, BorderLayout.SOUTH);
    }
    
    /**
     * Crée une ligne contenant un label et une palette de couleurs.
     *
     * @param libelle le texte du label
     * @param panelPalette le panneau contenant la palette
     * @return un panneau contenant le label et la palette
     */
    private JPanel creerLignePalette(String libelle, JPanel panelPalette) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(5, 0));
        
        JLabel titre = new JLabel(libelle);
        titre.setPreferredSize(new Dimension(60, 20));
        panel.add(titre, BorderLayout.WEST);
        
        panel.add(panelPalette, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Crée un panneau contenant une palette de couleurs sélectionnables.
     *
     * @param cible la cible de la palette ("BG" pour fond, "TEXT" pour texte)
     * @return un panneau contenant la palette de couleurs
     */
    private JPanel creerPanelPalette(String cible) {
        JPanel panelPalette = new JPanel();
        panelPalette.setLayout(new GridLayout(1, 7, 5, 5));
        ThemePaletteListener listener = new ThemePaletteListener(this, cible);
        
        for (Color couleur : PALETTE) {
            JPanel bordureBouton = new JPanel();
            bordureBouton.setLayout(new BorderLayout());
            bordureBouton.setBackground(Color.GRAY);
            bordureBouton.setOpaque(true);
            bordureBouton.setPreferredSize(new Dimension(22, 22));
            
            JPanel paddingBouton = new JPanel();
            paddingBouton.setLayout(new BorderLayout());
            paddingBouton.setOpaque(false);
            
            JPanel paddingNordBouton = new JPanel();
            paddingNordBouton.setPreferredSize(new Dimension(0, 1));
            paddingNordBouton.setOpaque(false);
            
            JPanel paddingSudBouton = new JPanel();
            paddingSudBouton.setPreferredSize(new Dimension(0, 1));
            paddingSudBouton.setOpaque(false);
            
            JPanel paddingEstBouton = new JPanel();
            paddingEstBouton.setPreferredSize(new Dimension(1, 0));
            paddingEstBouton.setOpaque(false);
            
            JPanel paddingOuestBouton = new JPanel();
            paddingOuestBouton.setPreferredSize(new Dimension(1, 0));
            paddingOuestBouton.setOpaque(false);
            
            paddingBouton.add(paddingNordBouton, BorderLayout.NORTH);
            paddingBouton.add(paddingSudBouton, BorderLayout.SOUTH);
            paddingBouton.add(paddingEstBouton, BorderLayout.EAST);
            paddingBouton.add(paddingOuestBouton, BorderLayout.WEST);
            
            JButton bouton = new JButton();
            bouton.setPreferredSize(new Dimension(20, 20));
            bouton.setBackground(couleur);
            bouton.setBorderPainted(false);
            bouton.setOpaque(true);
            bouton.addActionListener(listener);
            
            paddingBouton.add(bouton, BorderLayout.CENTER);
            bordureBouton.add(paddingBouton, BorderLayout.CENTER);
            bouton.putClientProperty("borderPanel", bordureBouton);
            bouton.putClientProperty("paddingPanel", paddingBouton);
            panelPalette.add(bordureBouton);
        }
        return panelPalette;
    }
    
    /**
     * Met à jour l'affichage des aperçus et des sélections dans les palettes.
     */
    public void mettreAJourApercus() {
        mettreAJourSelectionPalette(this.panelPaletteFond, this.couleurSelectionnee);
        mettreAJourSelectionPalette(this.panelPaletteTexte, this.couleurTexteSelectionnee);
        
        this.themeFictif.setColor(this.couleurSelectionnee);
        this.themeFictif.setTextColor(this.couleurTexteSelectionnee);
        
        if (this.rappelFictif.getTheme() == null) {
            this.rappelFictif.setTheme(this.themeFictif);
        }
        
        this.apercuRappel.refresh();
        
        this.apercuRappel.revalidate();
        this.apercuRappel.repaint();
        
        if (this.apercuRappel.getParent() != null) {
            this.apercuRappel.getParent().revalidate();
            this.apercuRappel.getParent().repaint();
        }
    }
    
    /**
     * Met à jour la sélection visuelle dans une palette de couleurs.
     *
     * @param panelPalette le panneau contenant la palette
     * @param couleurSelectionnee la couleur actuellement sélectionnée
     */
    private void mettreAJourSelectionPalette(JPanel panelPalette, Color couleurSelectionnee) {
        if (panelPalette == null) return;
        
        Component[] composants = panelPalette.getComponents();
        for (int i = 0; i < composants.length; i++) {
            JPanel bordureBouton = (JPanel) composants[i];
            Component[] composantsBordure = bordureBouton.getComponents();
            if (composantsBordure.length > 0) {
                JPanel paddingBouton = (JPanel) composantsBordure[0];

                Component[] composantsPadding = paddingBouton.getComponents();
                for (int j = 0; j < composantsPadding.length; j++) {
                    Component composantPadding = composantsPadding[j];
                    try {
                        JButton bouton = (JButton) composantPadding;
                        Color couleurBouton = bouton.getBackground();
                        if (couleurBouton.equals(couleurSelectionnee)) {
                            bordureBouton.setBackground(Color.BLACK);
                            bordureBouton.setPreferredSize(new Dimension(26, 26));
                            mettreAJourTaillePadding(paddingBouton, 3);
                        } else {
                            bordureBouton.setBackground(Color.GRAY);
                            bordureBouton.setPreferredSize(new Dimension(22, 22));
                            mettreAJourTaillePadding(paddingBouton, 1);
                        }
                        break;
                    } catch (ClassCastException e) {
                        // Si c'est pas un JButton, continuer
                    }
                }
            }
        }
        panelPalette.revalidate();
        panelPalette.repaint();
    }
    
    
    /**
     * Met à jour la taille du padding autour d'un bouton de couleur.
     *
     * @param panelPadding le panneau de padding à modifier
     * @param taille la nouvelle taille du padding en pixels
     */
    private void mettreAJourTaillePadding(JPanel panelPadding, int taille) {
        Component[] composants = panelPadding.getComponents();
        for (int i = 0; i < composants.length; i++) {
            Component composant = composants[i];
            
            // Ignorer le composant en CENTER (le bouton)
            try {
                JButton bouton = (JButton) composant;
                // Utiliser la variable pour éviter le warning
                if (bouton != null) {
                    continue;
                }
            } catch (ClassCastException e) {
                // Ce n'est pas un bouton, c'est un padding
            }
            
            // C'est un panneau de padding
            try {
                JPanel padding = (JPanel) composant;
                Dimension tailleActuelle = padding.getPreferredSize();
                // Identifier le type de padding par sa taille
                // NORTH/SOUTH ont largeur 0, EAST/WEST ont hauteur 0
                if (tailleActuelle.width == 0) {
                    // C'est NORTH ou SOUTH
                    padding.setPreferredSize(new Dimension(0, taille));
                } else if (tailleActuelle.height == 0) {
                    // C'est EAST ou WEST
                    padding.setPreferredSize(new Dimension(taille, 0));
                }
            } catch (ClassCastException e) {
                // Ignorer les autres types
            }
        }
    }
    
    /**
     * Modifie la couleur de fond sélectionnée.
     *
     * @param couleur la nouvelle couleur de fond
     */
    public void setSelectedColor(Color couleur) { 
        this.couleurSelectionnee = couleur; 
    }
    
    /**
     * Modifie la couleur de texte sélectionnée.
     *
     * @param couleur la nouvelle couleur de texte
     */
    public void setSelectedTextColor(Color couleur) { 
        this.couleurTexteSelectionnee = couleur; 
    }
    
    /**
     * Méthode appelée lors de la sauvegarde du thème.
     * Crée ou met à jour le thème avec les couleurs sélectionnées.
     */
    public void onSave() {
        if (this.theme == null) {
            this.theme = new Theme(this.couleurSelectionnee, this.couleurTexteSelectionnee);
        } else {
            this.theme.setColor(this.couleurSelectionnee);
            this.theme.setTextColor(this.couleurTexteSelectionnee);
        }
        
        this.confirme = true;
        this.dispose();
    }
    
    /**
     * Méthode appelée lors de la sélection d'une couleur de fond.
     */
    public void onSelectColor() {}
    
    /**
     * Méthode appelée lors de la sélection d'une couleur de texte.
     */
    public void onSelectTextColor() {}
    
    /**
     * Indique si la création/modification du thème a été confirmée.
     *
     * @return true si la création/modification a été confirmée, false sinon
     */
    public boolean isConfirmed() {
        return this.confirme;
    }
    
    /**
     * Renvoie le thème créé ou modifié.
     *
     * @return le thème créé ou modifié
     */
    public Theme getTheme() {
        return this.theme;
    }
}
