package fr.sarahmaylee.papillon.ui.panels;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;
import fr.sarahmaylee.papillon.ui.listeners.SettingsFontSizeListener;
import fr.sarahmaylee.papillon.utils.Settings;

/**
 * La classe <code>SettingsAppearancePanel</code> représente le panneau
 * de configuration de l'apparence et de l'accessibilité dans les paramètres.
 * Il permet de modifier la police, la taille de police et le mode d'accessibilité.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 */
public class SettingsAppearancePanel extends JPanel {
    
    /**
     * La boîte de dialogue de paramètres parente.
     */
    private SettingsDialog parentDialog;
    
    /**
     * Liste déroulante pour sélectionner la police.
     */
    private JComboBox<String> comboPolice;
    
    /**
     * Champ de texte pour saisir la taille de police.
     */
    private JTextField champTaillePolice;
    
    /**
     * Bouton pour diminuer la taille de police.
     */
    private JButton boutonDiminuerTaille;
    
    /**
     * Bouton pour augmenter la taille de police.
     */
    private JButton boutonAugmenterTaille;
    
    /**
     * Liste déroulante pour sélectionner le mode d'accessibilité.
     */
    private JComboBox<String> comboModeAccessibilite;
    
    
    /**
     * Constructeur de SettingsAppearancePanel.
     * Initialise les composants et charge les paramètres actuels.
     *
     * @param parentDialog la boîte de dialogue de paramètres parente
     */
    public SettingsAppearancePanel(SettingsDialog parentDialog) {
        this.parentDialog = parentDialog;
        initComponents();
        layoutComponents();
        chargerParametres();
    }
    
    
    /**
     * Initialise tous les composants du panneau.
     */
    private void initComponents() {
        this.comboPolice = new JComboBox<String>();
        String[] nomsPolices = {"SansSerif", "Serif", "Monospaced", "Dialog", "DialogInput"};
        for (String nomPolice : nomsPolices) {
            this.comboPolice.addItem(nomPolice);
        }
        this.comboPolice.setPreferredSize(new Dimension(150, 25));
        
        this.champTaillePolice = new JTextField("12", 3);
        this.champTaillePolice.setHorizontalAlignment(JTextField.CENTER);
        this.boutonDiminuerTaille = new JButton("-");
        this.boutonDiminuerTaille.addActionListener(new SettingsFontSizeListener(this.parentDialog, -1));
        this.boutonAugmenterTaille = new JButton("+");
        this.boutonAugmenterTaille.addActionListener(new SettingsFontSizeListener(this.parentDialog, 1));
        
        this.comboModeAccessibilite = new JComboBox<String>();
        String[] libellesAccessibilite = {"Par défaut","Protanopie (Rouge faible)","Deutéranopie (Vert faible)","Tritanopie (Bleu faible)"};
        for (String libelle : libellesAccessibilite) {
            this.comboModeAccessibilite.addItem(libelle);
        }
        this.comboModeAccessibilite.setPreferredSize(new Dimension(200, 25));
    }
    
    
    /**
     * Organise la disposition des composants dans le panneau.
     */
    private void layoutComponents() {
        this.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.weighty = 0.0;
        c.insets = new Insets(5, 5, 10, 5);
        JLabel titre = new JLabel("Accessibilité et Apparence");
        titre.setFont(titre.getFont().deriveFont(Font.BOLD, 20f));
        this.add(titre, c);
        
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(60, 5, 60, 5);
        JLabel labelPolice = new JLabel("Police :");
        labelPolice.setPreferredSize(new Dimension(80, 20));
        this.add(labelPolice, c);
        
        c.gridx = 1;
        c.gridy = 1;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(60, 5, 60, 5);
        this.add(this.comboPolice, c);
        
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(60, 5, 60, 5);
        JLabel labelTaille = new JLabel("Taille :");
        labelTaille.setPreferredSize(new Dimension(80, 20));
        this.add(labelTaille, c);
        
        JPanel panelTaille = new JPanel();
        panelTaille.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelTaille.add(this.boutonDiminuerTaille);
        this.champTaillePolice.setPreferredSize(new Dimension(40, 25));
        panelTaille.add(this.champTaillePolice);
        panelTaille.add(new JLabel(" pt"));
        panelTaille.add(this.boutonAugmenterTaille);
        
        c.gridx = 1;
        c.gridy = 2;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(60, 5, 60, 5);
        this.add(panelTaille, c);
        
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.insets = new Insets(60, 5, 5, 5);
        JLabel labelMode = new JLabel("Daltonisme :");
        labelMode.setPreferredSize(new Dimension(100, 20));
        this.add(labelMode, c);
        
        c.gridx = 1;
        c.gridy = 3;
        c.gridwidth = 1;
        c.gridheight = 1;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(60, 5, 5, 5);
        this.add(this.comboModeAccessibilite, c);
    }
    
    
    /**
     * Charge les paramètres actuels depuis Settings et les affiche.
     */
    private void chargerParametres() {
        Settings parametres = Settings.getInstance();
        
        Font policeActuelle = parametres.getFont();
        String nomPoliceExact = parametres.getFontName();
        this.comboPolice.setSelectedItem(nomPoliceExact);
        this.champTaillePolice.setText(String.valueOf(policeActuelle.getSize()));
        
        String codeMode = parametres.getAccessibilityMode();
        String libelleMode = Settings.getAccessibilityModeLabel(codeMode);
        this.comboModeAccessibilite.setSelectedItem(libelleMode);
    }
    
    
    /**
     * Renvoie le nom de la police sélectionnée.
     *
     * @return le nom de la police sélectionnée
     */
    public String getSelectedFontName() {
        return (String) this.comboPolice.getSelectedItem();
    }
    
    
    /**
     * Renvoie la taille de police sélectionnée.
     * La taille est limitée entre 4 et 20.
     *
     * @return la taille de police sélectionnée
     */
    public int getSelectedFontSize() {
        try {
            int taille = Integer.parseInt(this.champTaillePolice.getText());
            if (taille < 4) taille = 4;
            if (taille > 20) taille = 20;
            return taille;
        } catch (NumberFormatException exception) {
            return 12;
        }
    }
    
    
    /**
     * Renvoie le code du mode d'accessibilité sélectionné.
     *
     * @return le code du mode d'accessibilité sélectionné
     */
    public String getSelectedAccessibilityMode() {
        String libelleSelectionne = (String) this.comboModeAccessibilite.getSelectedItem();
        return Settings.getAccessibilityModeFromLabel(libelleSelectionne);
    }
    
    
    /**
     * Renvoie le champ de texte pour la taille de police.
     *
     * @return le champ de texte pour la taille de police
     */
    public JTextField getFontSizeField() {
        return this.champTaillePolice;
    }
}
