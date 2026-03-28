package fr.sarahmaylee.papillon.ui.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JPanel;
import javax.swing.JRadioButton;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.listeners.ThemeRadioItemListener;
import fr.sarahmaylee.papillon.ui.listeners.ThemeRadioMouseListener;

/**
 * La classe <code>ThemeRadioButton</code> représente un bouton radio personnalisé
 * pour sélectionner un thème. Il affiche visuellement le thème avec un carré
 * divisé en deux parties (couleur de fond et couleur de texte).
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Theme
 */
public class ThemeRadioButton extends JPanel {
    
    /**
     * Le bouton radio associé (invisible mais utilisé pour la sélection).
     */
    private JRadioButton boutonRadio;
    
    /**
     * Panneau représentant la partie gauche du carré (couleur de fond).
     */
    private JPanel partieGauche;
    
    /**
     * Panneau représentant la partie droite du carré (couleur de texte).
     */
    private JPanel partieDroite;
    
    /**
     * Panneau représentant la bordure du carré.
     */
    private JPanel bordureCarre;
    
    /**
     * Panneau de padding autour du carré.
     */
    private JPanel paddingCarre;
    
    /**
     * Panneaux de padding pour éviter d'utiliser getConstraints().
     */
    private JPanel paddingNord;
    private JPanel paddingSud;
    private JPanel paddingEst;
    private JPanel paddingOuest;
    
    /**
     * Le thème associé à ce bouton radio.
     */
    private Theme theme;
    
    
    /**
     * Constructeur de ThemeRadioButton.
     * Initialise le bouton radio et l'affichage visuel du thème.
     *
     * @param theme le thème à afficher
     */
    public ThemeRadioButton(Theme theme) {
        this.theme = theme;
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        this.setOpaque(false);
        
        this.boutonRadio = new JRadioButton();
        this.boutonRadio.setOpaque(false);
        this.boutonRadio.setVisible(false); 
        
        this.partieGauche = new JPanel();
        this.partieGauche.setPreferredSize(new Dimension(10, 20));
        this.partieGauche.setBackground(theme.getColor());
        this.partieGauche.setOpaque(true);
        
        this.partieDroite = new JPanel();
        this.partieDroite.setPreferredSize(new Dimension(10, 20));
        this.partieDroite.setBackground(theme.getTextColor());
        this.partieDroite.setOpaque(true);
        
        JPanel carreDivise = new JPanel();
        carreDivise.setLayout(new BorderLayout());
        carreDivise.setOpaque(false);
        carreDivise.add(this.partieGauche, BorderLayout.WEST);
        carreDivise.add(this.partieDroite, BorderLayout.EAST);
        
        this.bordureCarre = new JPanel();
        this.bordureCarre.setLayout(new BorderLayout());
        this.bordureCarre.setBackground(Color.BLACK);
        this.bordureCarre.setOpaque(true);
        this.bordureCarre.setPreferredSize(new Dimension(22, 22));
        
        this.paddingCarre = new JPanel();
        this.paddingCarre.setLayout(new BorderLayout());
        this.paddingCarre.setOpaque(false);
        
        this.paddingNord = new JPanel();
        this.paddingNord.setPreferredSize(new Dimension(0, 1));
        this.paddingNord.setOpaque(false);
        this.paddingSud = new JPanel();
        this.paddingSud.setPreferredSize(new Dimension(0, 1));
        this.paddingSud.setOpaque(false);
        this.paddingEst = new JPanel();
        this.paddingEst.setPreferredSize(new Dimension(1, 0));
        this.paddingEst.setOpaque(false);
        this.paddingOuest = new JPanel();
        this.paddingOuest.setPreferredSize(new Dimension(1, 0));
        this.paddingOuest.setOpaque(false);
        
        this.paddingCarre.add(this.paddingNord, BorderLayout.NORTH);
        this.paddingCarre.add(this.paddingSud, BorderLayout.SOUTH);
        this.paddingCarre.add(this.paddingEst, BorderLayout.EAST);
        this.paddingCarre.add(this.paddingOuest, BorderLayout.WEST);
        this.paddingCarre.add(carreDivise, BorderLayout.CENTER);
        
        this.bordureCarre.add(this.paddingCarre, BorderLayout.CENTER);
        
        this.boutonRadio.addItemListener(new ThemeRadioItemListener(this));
        
        this.bordureCarre.addMouseListener(new ThemeRadioMouseListener(this));
        
        mettreAJourApparence();
        
        this.add(this.boutonRadio);
        this.add(this.bordureCarre);
    }
    
    
    /**
     * Met à jour l'apparence du bouton selon son état de sélection.
     */
    public void mettreAJourApparence() {
        if (this.boutonRadio.isSelected()) {
            this.bordureCarre.setBackground(new Color(33, 150, 243)); 
            this.bordureCarre.setPreferredSize(new Dimension(26, 26));
            ajusterPadding(3);
        } else {
            this.bordureCarre.setBackground(Color.BLACK);
            this.bordureCarre.setPreferredSize(new Dimension(22, 22));
            ajusterPadding(1);
        }
        this.bordureCarre.revalidate();
        this.bordureCarre.repaint();
    }
    
    
    /**
     * Ajuste le padding autour du carré selon l'épaisseur de bordure.
     *
     * @param epaisseur l'épaisseur du padding en pixels
     */
    private void ajusterPadding(int epaisseur) {
        this.paddingNord.setPreferredSize(new Dimension(0, epaisseur));
        this.paddingSud.setPreferredSize(new Dimension(0, epaisseur));
        this.paddingEst.setPreferredSize(new Dimension(epaisseur, 0));
        this.paddingOuest.setPreferredSize(new Dimension(epaisseur, 0));
    }
    
    
    /**
     * Renvoie le bouton radio associé.
     *
     * @return le bouton radio associé
     */
    public JRadioButton getRadioButton() {
        return this.boutonRadio;
    }
    
    
    /**
     * Renvoie le thème associé à ce bouton radio.
     *
     * @return le thème associé
     */
    public Theme getTheme() {
        return this.theme;
    }
    
    
    /**
     * Modifie les couleurs affichées du thème.
     *
     * @param couleurFond la nouvelle couleur de fond
     * @param couleurTexte la nouvelle couleur de texte
     */
    public void setCouleurs(Color couleurFond, Color couleurTexte) {
        this.partieGauche.setBackground(couleurFond);
        this.partieDroite.setBackground(couleurTexte);
        this.partieGauche.repaint();
        this.partieDroite.repaint();
    }
}
