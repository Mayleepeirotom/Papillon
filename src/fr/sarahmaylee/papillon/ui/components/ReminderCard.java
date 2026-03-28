package fr.sarahmaylee.papillon.ui.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.ui.listeners.ButtonPanelMouseListener;
import fr.sarahmaylee.papillon.utils.Settings;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * La classe <code>ReminderCard</code> représente une carte visuelle pour afficher
 * un rappel dans l'interface utilisateur. Elle affiche le titre, le contenu,
 * un bandeau coloré selon le thème, et des boutons d'action.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Reminder
 */
public class ReminderCard extends JPanel {
    
    /**
     * Le rappel associé à cette carte.
     */
    private Reminder rappel;
    
    /**
     * Zone de texte pour afficher le titre du rappel.
     */
    private JTextArea zoneTitre;
    
    /**
     * Label indiquant que le contenu est vide.
     */
    private JLabel labelIndicateurVide;
    
    /**
     * Zone de texte pour afficher le contenu du rappel.
     */
    private JTextArea zoneContenu;
    
    /**
     * Indique si le contenu est visible ou non.
     */
    private boolean contenuVisible;
    
    /**
     * Bouton pour modifier le rappel.
     */
    private JButton boutonModifier;
    
    /**
     * Bouton pour supprimer le rappel.
     */
    private JButton boutonSupprimer;
    
    /**
     * Bouton pour déplacer le rappel vers le haut.
     */
    private JButton boutonMonter;
    
    /**
     * Bouton pour déplacer le rappel vers le bas.
     */
    private JButton boutonDescendre;
    
    /**
     * Panneau représentant le bandeau coloré latéral.
     */
    private BandeauColore panelBandeau;
    
    /**
     * Panneau contenant le contenu principal de la carte.
     */
    private JPanel panelContenu;
    
    /**
     * Panneau contenant les boutons d'action.
     */
    private JPanel panelBoutons;
    
    /**
     * Largeur totale des boutons d'action.
     */
    private int largeurBoutons;
    
    /**
     * Indique si la carte est survolée par la souris.
     */
    private boolean estSurvole;
    
    
    /**
     * Constructeur de ReminderCard.
     * Initialise tous les composants et configure l'affichage.
     *
     * @param rappel le rappel à afficher dans cette carte
     */
    public ReminderCard(Reminder rappel) {
        this.rappel = rappel;
        this.contenuVisible = false;
        this.estSurvole = false;
        initComponents();
        layoutComponents();
        mettreAJourBandeau();
        configurerMouseListener();
        
        this.setMinimumSize(new Dimension(0, this.getPreferredSize().height));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, this.getPreferredSize().height));
    }
    
    /**
     * Renvoie la taille maximale de la carte.
     * La largeur peut être illimitée.
     *
     * @return la dimension maximale de la carte
     */
    @Override
    public Dimension getMaximumSize() {
        Dimension dimension = super.getMaximumSize();
        dimension.width = Integer.MAX_VALUE;
        return dimension;
    }
    
    /**
     * Renvoie la taille minimale de la carte.
     * La largeur minimale est 0.
     *
     * @return la dimension minimale de la carte
     */
    @Override
    public Dimension getMinimumSize() {
        Dimension dimension = super.getMinimumSize();
        dimension.width = 0;
        return dimension;
    }
    
    
    /**
     * Initialise tous les composants de la carte.
     */
    private void initComponents() {
        this.setLayout(new BorderLayout());
        this.setOpaque(false); 
        this.setBackground(Color.WHITE);
        
        this.panelBandeau = new BandeauColore();
        this.panelBandeau.setPreferredSize(new Dimension(8, 0));
        this.panelBandeau.setMinimumSize(new Dimension(8, 0));
        this.panelBandeau.setMaximumSize(new Dimension(8, Integer.MAX_VALUE));
        this.panelBandeau.setOpaque(true);
        
        this.panelContenu = new JPanel();
        this.panelContenu.setLayout(new BorderLayout());
        this.panelContenu.setOpaque(false);
        
        Font policeDeBase = Settings.getInstance().getFont();
        
        this.zoneTitre = new ZoneTitreAvecLargeurLimitee(this.rappel.getTitle());
        this.zoneTitre.setFont(policeDeBase.deriveFont(Font.BOLD, policeDeBase.getSize() + 2f));
        this.zoneTitre.setEditable(false);
        this.zoneTitre.setFocusable(false);
        this.zoneTitre.setLineWrap(true);
        this.zoneTitre.setWrapStyleWord(true);
        this.zoneTitre.setOpaque(false);
        this.zoneTitre.setRows(1);
        this.zoneTitre.setMinimumSize(new Dimension(0, 0));
        
        this.labelIndicateurVide = new JLabel("(vide)");
        this.labelIndicateurVide.setFont(policeDeBase.deriveFont(Font.ITALIC, policeDeBase.getSize() - 1f));
        this.labelIndicateurVide.setForeground(new Color(150, 150, 150)); 
        this.labelIndicateurVide.setVerticalAlignment(JLabel.CENTER);
        this.labelIndicateurVide.setVisible(false); 
        
        this.zoneContenu = new ZoneContenuAvecLimiteLignes();
        this.zoneContenu.setFont(policeDeBase);
        this.zoneContenu.setEditable(false);
        this.zoneContenu.setFocusable(false);
        this.zoneContenu.setLineWrap(true);
        this.zoneContenu.setWrapStyleWord(true);
        this.zoneContenu.setOpaque(false);
        this.zoneContenu.setRows(4); 
        mettreAJourZoneContenu();
        this.zoneContenu.setVisible(false);
        
        this.boutonModifier = UIUtils.creerBoutonImage("ressources/img/BoutonEditClear.png");
        
        this.boutonSupprimer = UIUtils.creerBoutonImage("ressources/img/BinClear.png");
        this.boutonSupprimer.setEnabled(true); 
        
        this.boutonMonter = UIUtils.creerBoutonImage("ressources/img/UpClear.png");
        this.boutonDescendre = UIUtils.creerBoutonImage("ressources/img/DownClear.png");
        
        this.boutonModifier.setVisible(false);
        this.boutonSupprimer.setVisible(false);
        this.boutonMonter.setVisible(false);
        this.boutonDescendre.setVisible(false);
    }
    
    
    /**
     * Organise la disposition des composants dans la carte.
     */
    private void layoutComponents() {
        JPanel panelTitreBoutons = new JPanel();
        panelTitreBoutons.setLayout(new BorderLayout());
        panelTitreBoutons.setOpaque(false);
        
        JPanel panelTitreAvecIndicateur = new JPanel();
        panelTitreAvecIndicateur.setLayout(new BorderLayout());
        panelTitreAvecIndicateur.setOpaque(false);
        panelTitreAvecIndicateur.add(this.zoneTitre, BorderLayout.NORTH);
        panelTitreAvecIndicateur.add(this.labelIndicateurVide, BorderLayout.CENTER);
        
        this.panelBoutons = new JPanel();
        this.panelBoutons.setLayout(new BorderLayout());
        this.panelBoutons.setOpaque(false);
        
        JPanel panelEdition = new JPanel();
        panelEdition.setLayout(new FlowLayout(FlowLayout.RIGHT, 3, 0));
        panelEdition.setOpaque(false);
        panelEdition.add(this.boutonModifier);
        panelEdition.add(this.boutonSupprimer);
        
        JPanel panelDeplacement = new JPanel();
        panelDeplacement.setLayout(new GridLayout(2, 1, 0, 3));
        panelDeplacement.setOpaque(false);
        panelDeplacement.add(this.boutonMonter);
        panelDeplacement.add(this.boutonDescendre);
        
        int largeurBoutonEdit = this.boutonModifier.getPreferredSize().width;
        int largeurBoutonSupp = this.boutonSupprimer.getPreferredSize().width;
        int largeurBoutonFleche = this.boutonMonter.getPreferredSize().width;
        this.largeurBoutons = largeurBoutonEdit + 3 + largeurBoutonSupp + largeurBoutonFleche + 10;
        
        int hauteurBoutonEdit = this.boutonModifier.getPreferredSize().height;
        int hauteurBoutonFleche = this.boutonMonter.getPreferredSize().height;
        int hauteurBoutons = Math.max(hauteurBoutonEdit, hauteurBoutonFleche * 2 + 3);
        int paddingVertical = 8;
        
        JPanel panelBoutonsInterne = new JPanel();
        panelBoutonsInterne.setLayout(new BorderLayout());
        panelBoutonsInterne.setOpaque(false);
        
        JPanel paddingHaut = new JPanel();
        paddingHaut.setPreferredSize(new Dimension(0, paddingVertical));
        paddingHaut.setOpaque(false);
        
        JPanel paddingBas = new JPanel();
        paddingBas.setPreferredSize(new Dimension(0, paddingVertical));
        paddingBas.setOpaque(false);
        
        panelBoutonsInterne.add(paddingHaut, BorderLayout.NORTH);
        panelBoutonsInterne.add(panelEdition, BorderLayout.CENTER);
        panelBoutonsInterne.add(panelDeplacement, BorderLayout.EAST);
        panelBoutonsInterne.add(paddingBas, BorderLayout.SOUTH);
        
        this.panelBoutons.add(panelBoutonsInterne, BorderLayout.CENTER);
        
        this.panelBoutons.setPreferredSize(new Dimension(this.largeurBoutons, hauteurBoutons + paddingVertical * 2));
        this.panelBoutons.setMinimumSize(new Dimension(this.largeurBoutons, hauteurBoutons + paddingVertical * 2));
        this.panelBoutons.setMaximumSize(new Dimension(this.largeurBoutons, hauteurBoutons + paddingVertical * 2));
        
        ((ZoneTitreAvecLargeurLimitee) this.zoneTitre).setLargeurBoutons(this.largeurBoutons);
        
        panelTitreBoutons.add(panelTitreAvecIndicateur, BorderLayout.CENTER);
        panelTitreBoutons.add(this.panelBoutons, BorderLayout.EAST);
        
        JPanel panelCentre = new JPanel();
        panelCentre.setLayout(new BorderLayout());
        panelCentre.setOpaque(false);
        panelCentre.add(panelTitreBoutons, BorderLayout.NORTH);
        panelCentre.add(this.zoneContenu, BorderLayout.CENTER);
        
        JPanel contenuAvecPadding = new JPanel();
        contenuAvecPadding.setLayout(new BorderLayout());
        contenuAvecPadding.setOpaque(false);
        
        JPanel paddingNord = new JPanel();
        paddingNord.setPreferredSize(new Dimension(0, 15));
        paddingNord.setOpaque(false);
        
        JPanel paddingSud = new JPanel();
        paddingSud.setPreferredSize(new Dimension(0, 15));
        paddingSud.setOpaque(false);
        
        JPanel paddingEst = new JPanel();
        paddingEst.setPreferredSize(new Dimension(15, 0));
        paddingEst.setOpaque(false);
        
        JPanel paddingOuest = new JPanel();
        paddingOuest.setPreferredSize(new Dimension(15, 0));
        paddingOuest.setOpaque(false);
        
        contenuAvecPadding.add(paddingNord, BorderLayout.NORTH);
        contenuAvecPadding.add(paddingSud, BorderLayout.SOUTH);
        contenuAvecPadding.add(paddingEst, BorderLayout.EAST);
        contenuAvecPadding.add(paddingOuest, BorderLayout.WEST);
        contenuAvecPadding.add(panelCentre, BorderLayout.CENTER);
        
        this.panelContenu.add(contenuAvecPadding, BorderLayout.CENTER);
        
        this.add(this.panelBandeau, BorderLayout.WEST);
        this.add(this.panelContenu, BorderLayout.CENTER);
    }
    
    
    /**
     * Configure les listeners de souris pour tous les composants de la carte.
     */
    private void configurerMouseListener() {
        ButtonPanelMouseListener listener = new ButtonPanelMouseListener(this);
        
        this.addMouseListener(listener);
        this.panelContenu.addMouseListener(listener);
        this.zoneTitre.addMouseListener(listener);
        this.zoneContenu.addMouseListener(listener);
        this.labelIndicateurVide.addMouseListener(listener);
        this.panelBoutons.addMouseListener(listener);
        this.boutonModifier.addMouseListener(listener);
        this.boutonSupprimer.addMouseListener(listener);
        this.boutonMonter.addMouseListener(listener);
        this.boutonDescendre.addMouseListener(listener);
    }
    
    
    /**
     * Affiche les boutons d'action de la carte.
     */
    public void afficherBoutons() {
        this.boutonModifier.setVisible(true);
        this.boutonSupprimer.setVisible(true);
        this.boutonSupprimer.setEnabled(true); 
        this.boutonMonter.setVisible(true);
        this.boutonDescendre.setVisible(true);
        if (!hasContent()) {
            this.labelIndicateurVide.setVisible(true);
        }
        this.revalidate();
        this.repaint();
    }
    
    
    /**
     * Cache les boutons d'action de la carte.
     */
    public void cacherBoutons() {
        this.boutonModifier.setVisible(false);
        this.boutonSupprimer.setVisible(false);
        this.boutonMonter.setVisible(false);
        this.boutonDescendre.setVisible(false);
        this.labelIndicateurVide.setVisible(false);
        this.revalidate();
        this.repaint();
    }
    
    
    /**
     * Modifie l'état de survol de la carte.
     *
     * @param survole true si la carte est survolée, false sinon
     */
    public void setEstSurvole(boolean survole) {
        this.estSurvole = survole;
        
        if (survole) {
            this.panelBandeau.setPreferredSize(new Dimension(12, 0));
            this.panelBandeau.setMinimumSize(new Dimension(12, 0));
            this.panelBandeau.setMaximumSize(new Dimension(12, Integer.MAX_VALUE));
        } else {
            this.panelBandeau.setPreferredSize(new Dimension(8, 0));
            this.panelBandeau.setMinimumSize(new Dimension(8, 0));
            this.panelBandeau.setMaximumSize(new Dimension(8, Integer.MAX_VALUE));
        }
        
        this.revalidate();
        this.repaint();
    }
    
    
    /**
     * Met à jour l'affichage de la zone de contenu.
     */
    private void mettreAJourZoneContenu() {
        String contenu = this.rappel.getContent();
        
        Color couleurTexte;
        if (this.rappel.getTheme() != null) {
            couleurTexte = this.rappel.getTheme().getTextColor();
            couleurTexte = appliquerFiltreAccessibilite(couleurTexte);
        } else {
            couleurTexte = Color.BLACK;
        }
        
        this.zoneContenu.setForeground(couleurTexte);
        
        if (contenu != null && !contenu.isEmpty()) {
            this.zoneContenu.setText(contenu);
        } else {
            this.zoneContenu.setText("(Vide)");
        }
    }
    
    
    /**
     * Met à jour l'affichage du bandeau coloré selon le thème du rappel.
     */
    private void mettreAJourBandeau() {
        Color couleurTheme;
        Color couleurTexte;
        if (this.rappel.getTheme() != null) {
            couleurTheme = this.rappel.getTheme().getColor();
            couleurTexte = this.rappel.getTheme().getTextColor();
            
            couleurTheme = appliquerFiltreAccessibilite(couleurTheme);
            couleurTexte = appliquerFiltreAccessibilite(couleurTexte);
        } else {
            couleurTheme = Color.WHITE;
            couleurTexte = Color.BLACK;
        }
        
        this.panelBandeau.setCouleur(couleurTheme);
        this.panelBandeau.revalidate();
        this.panelBandeau.repaint();
        
        this.zoneTitre.setForeground(couleurTexte);
        
        mettreAJourZoneContenu();
        
        this.revalidate();
        this.repaint();
    }
    
    
    /**
     * Bascule la visibilité du contenu du rappel.
     */
    public void toggleContentVisibility() {
        this.contenuVisible = !this.contenuVisible;
        this.zoneContenu.setVisible(this.contenuVisible);
        
        if (this.contenuVisible) {
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        } else {
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, this.getPreferredSize().height));
        }
        
        this.setMinimumSize(new Dimension(0, this.getPreferredSize().height));
        
        this.revalidate();
        this.repaint();
        
        if (this.getParent() != null) {
            this.getParent().revalidate();
            this.getParent().repaint();
        }
    }
    
    /**
     * Ferme le contenu du rappel s'il est ouvert.
     */
    public void closeContent() {
        if (this.contenuVisible) {
            this.contenuVisible = false;
            this.zoneContenu.setVisible(false);
            this.setMaximumSize(new Dimension(Integer.MAX_VALUE, this.getPreferredSize().height));
            this.setMinimumSize(new Dimension(0, this.getPreferredSize().height));
            
            this.revalidate();
            this.repaint();
            
            if (this.getParent() != null) {
                this.getParent().revalidate();
                this.getParent().repaint();
            }
        }
    }
    
    /**
     * Indique si le contenu est visible.
     *
     * @return true si le contenu est visible, false sinon
     */
    public boolean isContentVisible() {
        return this.contenuVisible;
    }
    
    
    /**
     * Dessine la carte avec son fond et ses effets visuels.
     *
     * @param pinceau le pinceau pour dessiner
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();
        
        if (this.isOpaque()) {
            secondPinceau.setColor(this.getBackground());
            secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        }
        
        int largeur = this.getWidth();
        int hauteur = this.getHeight();
        int largeurBandeau = this.panelBandeau.getWidth();
        
        if (largeurBandeau <= 0) {
            if (this.estSurvole) {
                largeurBandeau = 12;
            } else {
                largeurBandeau = 8;
            }
        }
        
        int xContenu = largeurBandeau;
        int largeurContenu = largeur - largeurBandeau;
        
        if (this.estSurvole) {
            secondPinceau.setColor(new Color(230, 240, 255));
            secondPinceau.fillRect(xContenu, 0, largeurContenu, hauteur);
            
            secondPinceau.setColor(new Color(0, 0, 0, 50));
            secondPinceau.fillRect(xContenu + 2, hauteur - 3, largeurContenu - 4, 3);
        } else {
            secondPinceau.setColor(Color.WHITE);
            secondPinceau.fillRect(xContenu, 0, largeurContenu, hauteur);
            
            secondPinceau.setColor(new Color(0, 0, 0, 20));
            secondPinceau.fillRect(xContenu + 1, hauteur - 2, largeurContenu - 2, 2);
        }
        
        secondPinceau.dispose();
        
        super.paintComponent(pinceau);
    }
    
    
    /**
     * Applique un filtre d'accessibilité à une couleur selon le mode configuré.
     *
     * @param couleur la couleur à filtrer
     * @return la couleur filtrée selon le mode d'accessibilité
     */
    private Color appliquerFiltreAccessibilite(Color couleur) {
        String mode = Settings.getInstance().getAccessibilityMode();
        
        if (mode == null || Settings.MODE_ACCESSIBILITE_NORMAL.equals(mode)) {
            return couleur;
        }
        
        int rouge = couleur.getRed();
        int vert = couleur.getGreen();
        int bleu = couleur.getBlue();
        
        switch (mode) {
            case Settings.MODE_ACCESSIBILITE_PROTANOPIE: // Rouge faible
                int grisP = (int)(0.299 * rouge + 0.587 * vert + 0.114 * bleu);
                return new Color(grisP, grisP, bleu);
                
            case Settings.MODE_ACCESSIBILITE_DEUTERANOPIE: // Vert faible
                int grisD = (int)(0.299 * rouge + 0.587 * vert + 0.114 * bleu);
                return new Color(rouge, grisD, bleu); 
                
            case Settings.MODE_ACCESSIBILITE_TRITANOPIE: // Bleu faible
                int grisT = (int)(0.299 * rouge + 0.587 * vert + 0.114 * bleu);
                return new Color(rouge, vert, grisT); 
                
            default:
                return couleur;
        }
    }
    
    
    /**
     * Indique si le rappel a un contenu non vide.
     *
     * @return true si le rappel a un contenu, false sinon
     */
    public boolean hasContent() {
        String contenu = this.rappel.getContent();
        return contenu != null && !contenu.trim().isEmpty();
    }
    
    
    /**
     * Renvoie le rappel associé à cette carte.
     *
     * @return le rappel associé à cette carte
     */
    public Reminder getReminder() {
        return this.rappel;
    }
    
    
    /**
     * Modifie le rappel associé à cette carte et met à jour l'affichage.
     *
     * @param rappel le nouveau rappel à associer à cette carte
     */
    public void setReminder(Reminder rappel) {
        this.rappel = rappel;
        this.zoneTitre.setText(rappel.getTitle());
        mettreAJourZoneContenu();
        mettreAJourBandeau();
    }
    
    
    /**
     * Renvoie le bouton de modification.
     *
     * @return le bouton de modification
     */
    public JButton getEditButton() {
        return this.boutonModifier;
    }
    
    
    /**
     * Renvoie le bouton de suppression.
     *
     * @return le bouton de suppression
     */
    public JButton getDeleteButton() {
        return this.boutonSupprimer;
    }
    
    
    /**
     * Renvoie le bouton pour monter le rappel.
     *
     * @return le bouton pour monter le rappel
     */
    public JButton getUpButton() {
        return this.boutonMonter;
    }
    
    
    /**
     * Renvoie le bouton pour descendre le rappel.
     *
     * @return le bouton pour descendre le rappel
     */
    public JButton getDownButton() {
        return this.boutonDescendre;
    }
    
    
    /**
     * Rafraîchit l'affichage de la carte avec les paramètres actuels.
     */
    public void refresh() {
        Font policeDeBase = Settings.getInstance().getFont();
        this.zoneTitre.setFont(policeDeBase.deriveFont(Font.BOLD, policeDeBase.getSize() + 2f));
        this.labelIndicateurVide.setFont(policeDeBase.deriveFont(Font.ITALIC, policeDeBase.getSize() - 1f));
        this.zoneContenu.setFont(policeDeBase);
        
        this.zoneTitre.setText(this.rappel.getTitle());
        mettreAJourZoneContenu();
        mettreAJourBandeau();
        this.revalidate();
        this.repaint();
    }
    
    
    /**
     * Ajoute un listener de souris sur les composants enfants de la carte.
     *
     * @param listener le listener de souris à ajouter
     */
    public void ajouterListenerSurComposantsEnfants(MouseListener listener) {
        this.panelContenu.addMouseListener(listener);
        this.zoneTitre.addMouseListener(listener);
        this.zoneContenu.addMouseListener(listener);
        this.labelIndicateurVide.addMouseListener(listener);
    }

}
