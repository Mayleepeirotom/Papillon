package fr.sarahmaylee.papillon.utils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.listeners.BoutonImageHoverListener;

/**
 * La classe <code>UIUtils</code> fournit des méthodes utilitaires statiques
 * pour créer et configurer des composants d'interface utilisateur.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class UIUtils {
    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private UIUtils() {
    }
    
    
    /**
     * Crée un panneau avec un padding uniforme sur tous les cotés.
     *
     * @param padding la taille du padding en pixels
     * @return un panneau avec padding configuré
     */
    public static JPanel creerPanelAvecPadding(int padding) {
        JPanel panelPadding = new JPanel();
        panelPadding.setLayout(new BorderLayout());
        panelPadding.setOpaque(false);
        
        JPanel paddingNord = new JPanel();
        paddingNord.setPreferredSize(new Dimension(0, padding));
        paddingNord.setOpaque(false);
        
        JPanel paddingSud = new JPanel();
        paddingSud.setPreferredSize(new Dimension(0, padding));
        paddingSud.setOpaque(false);
        
        JPanel paddingEst = new JPanel();
        paddingEst.setPreferredSize(new Dimension(padding, 0));
        paddingEst.setOpaque(false);
        
        JPanel paddingOuest = new JPanel();
        paddingOuest.setPreferredSize(new Dimension(padding, 0));
        paddingOuest.setOpaque(false);
        
        panelPadding.add(paddingNord, BorderLayout.NORTH);
        panelPadding.add(paddingSud, BorderLayout.SOUTH);
        panelPadding.add(paddingEst, BorderLayout.EAST);
        panelPadding.add(paddingOuest, BorderLayout.WEST);
        
        return panelPadding;
    }
    
    
    /**
     * Extrait le nom du fichier depuis un chemin complet.
     *
     * @param chemin le chemin complet du fichier
     * @return le nom du fichier sans le chemin
     */
    private static String extraireNomFichier(String chemin) {
        int dernierSlash = chemin.lastIndexOf('/');
        if (dernierSlash >= 0) {
            return chemin.substring(dernierSlash + 1);
        }
        return chemin;
    }
    
    
    /**
     * Crée un bouton avec une image redimensionnée selon le type d'icone.
     *
     * @param cheminImage le chemin vers l'image à utiliser
     * @return un bouton configuré avec l'image
     */
    public static JButton creerBoutonImage(String cheminImage) {
        ImageIcon iconeOriginale = new ImageIcon(cheminImage);
        
        String nomFichier = extraireNomFichier(cheminImage);
        boolean estFleche = nomFichier.equals("UpClear.png") || nomFichier.equals("DownClear.png") || nomFichier.equals("UpDark.png") || nomFichier.equals("DownDark.png");
        boolean estAddOuSettings = nomFichier.equals("AddClear.png") || nomFichier.equals("AddDark.png") || nomFichier.equals("SettingsClear.png") || nomFichier.equals("SettingsDark.png");
        
        int largeur;
        int hauteur;
        if (estFleche) {
            largeur = 10;
            hauteur = 10;
        } else if (estAddOuSettings) {
            largeur = 40;
            hauteur = 40;
        } else {
            largeur = 20;
            hauteur = 20;
        }
        
        Image image = iconeOriginale.getImage();
        Image imageRedimensionnee = image.getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
        ImageIcon icone = new ImageIcon(imageRedimensionnee);
        
        JButton bouton = new JButton(icone);
        bouton.setBorderPainted(false);
        bouton.setContentAreaFilled(false);
        bouton.setFocusPainted(false);
        Dimension taille = new Dimension(largeur, hauteur);
        bouton.setPreferredSize(taille);
        bouton.setMinimumSize(taille);
        bouton.setMaximumSize(taille);
        
        if (nomFichier.equals("BoutonEditClear.png") || nomFichier.equals("BinClear.png") ||
            nomFichier.equals("UpClear.png") ||
            nomFichier.equals("DownClear.png") ||
            nomFichier.equals("AddClear.png") ||
            nomFichier.equals("SettingsClear.png")) {
            bouton.addMouseListener(new BoutonImageHoverListener(bouton, cheminImage));
        }
        
        return bouton;
    }
    
    
    /**
     * Crée un bouton de validation vert.
     *
     * @param texte le texte du bouton
     * @return un bouton de validation configuré
     */
    public static JButton creerBoutonValider(String texte) {
        JButton bouton = new JButton(texte);
        bouton.setPreferredSize(new Dimension(120, 35));
        bouton.setBackground(new Color(76, 175, 80)); // vert
        bouton.setForeground(Color.WHITE);
        bouton.setOpaque(true);
        return bouton;
    }
    
    
    /**
     * Crée un bouton d'annulation rouge.
     *
     * @param texte le texte du bouton
     * @return un bouton d'annulation configuré
     */
    public static JButton creerBoutonAnnuler(String texte) {
        JButton bouton = new JButton(texte);
        bouton.setPreferredSize(new Dimension(120, 35));
        bouton.setBackground(new Color(244, 67, 54)); // rouge
        bouton.setForeground(Color.WHITE);
        bouton.setOpaque(true);
        return bouton;
    }
    
    
    /**
     * Crée un label pour afficher les messages d'erreur.
     *
     * @return un label configuré pour les erreurs (rouge, invisible par défaut)
     */
    public static JLabel creerLabelErreur() {
        JLabel labelErreur = new JLabel("");
        labelErreur.setForeground(Color.RED);
        labelErreur.setVisible(false);
        return labelErreur;
    }
    
    
    /**
     * Crée un panneau contenant les boutons Annuler et Valider pour une boîte de dialogue.
     *
     * @param listenerAnnuler le listener pour le bouton Annuler
     * @param listenerValider le listener pour le bouton Valider
     * @return un panneau avec les boutons configurés
     */
    public static JPanel creerPanelBoutonsDialog(ActionListener listenerAnnuler, ActionListener listenerValider) {
        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new FlowLayout(FlowLayout.RIGHT));
        
        JButton boutonAnnuler = creerBoutonAnnuler("Annuler");
        boutonAnnuler.addActionListener(listenerAnnuler);
        
        JButton boutonValider = creerBoutonValider("Valider");
        boutonValider.addActionListener(listenerValider);
        
        panelBoutons.add(boutonAnnuler);
        panelBoutons.add(boutonValider);
        
        return panelBoutons;
    }
    
    
    /**
     * Crée un panneau contenant des boutons personnalisés pour une boîte de dialogue.
     *
     * @param boutonAnnuler le bouton d'annulation
     * @param boutonValider le bouton de validation
     * @return un panneau avec les boutons configurés
     */
    public static JPanel creerPanelBoutonsDialog(JButton boutonAnnuler, JButton boutonValider) {
        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panelBoutons.add(boutonAnnuler);
        panelBoutons.add(boutonValider);
        return panelBoutons;
    }
    
    
    /**
     * Affiche une boîte de dialogue d'erreur.
     *
     * @param parent le composant parent de la boîte de dialogue
     * @param message le message d'erreur à afficher
     */
    public static void afficherErreur(Component parent, String message) {
        JOptionPane.showMessageDialog(
            parent,
            message,
            "Erreur",
            JOptionPane.ERROR_MESSAGE);
    }
    
    
    /**
     * Affiche une boîte de dialogue d'erreur avec le message d'une exception.
     *
     * @param parent le composant parent de la boîte de dialogue
     * @param message le message d'erreur à afficher
     * @param exception l'exception dont le message sera affiché
     */
    public static void afficherErreur(Component parent, String message, Exception exception) {
        String messageComplet = message + "\n" + exception.getMessage();
        afficherErreur(parent, messageComplet);
    }
    
    
    /**
     * Affiche une boîte de dialogue de confirmation.
     *
     * @param parent le composant parent de la boîte de dialogue
     * @param message le message de confirmation
     * @param titre le titre de la boîte de dialogue
     * @return true si l'utilisateur a choisi Oui, false sinon
     */
    public static boolean demanderConfirmation(Component parent, String message, String titre) {
        JOptionPane optionPane = new JOptionPane(
            message,
            JOptionPane.QUESTION_MESSAGE,
            JOptionPane.YES_NO_OPTION);
        
        JDialog dialog = optionPane.createDialog(parent, titre);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
        
        Object valeur = optionPane.getValue();
        if (valeur == null) {
            return false;
        }
        
        if (valeur instanceof Integer) {
            return ((Integer) valeur) == JOptionPane.YES_OPTION;
        }
        
        return false;
    }
    
    
    /**
     * Crée un panneau avec un padding vertical et horizontal différent.
     *
     * @param paddingVertical le padding vertical en pixels
     * @param paddingHorizontal le padding horizontal en pixels
     * @return un panneau avec padding configuré
     */
    public static JPanel creerPanelAvecPaddingVertical(int paddingVertical, int paddingHorizontal) {
        JPanel panelPadding = new JPanel();
        panelPadding.setLayout(new BorderLayout());
        panelPadding.setOpaque(false);
        
        JPanel paddingNord = new JPanel();
        paddingNord.setPreferredSize(new Dimension(0, paddingVertical));
        paddingNord.setOpaque(false);
        
        JPanel paddingSud = new JPanel();
        paddingSud.setPreferredSize(new Dimension(0, paddingVertical));
        paddingSud.setOpaque(false);
        
        JPanel paddingEst = new JPanel();
        paddingEst.setPreferredSize(new Dimension(paddingHorizontal, 0));
        paddingEst.setOpaque(false);
        
        JPanel paddingOuest = new JPanel();
        paddingOuest.setPreferredSize(new Dimension(paddingHorizontal, 0));
        paddingOuest.setOpaque(false);
        
        panelPadding.add(paddingNord, BorderLayout.NORTH);
        panelPadding.add(paddingSud, BorderLayout.SOUTH);
        panelPadding.add(paddingEst, BorderLayout.EAST);
        panelPadding.add(paddingOuest, BorderLayout.WEST);
        
        return panelPadding;
    }
    
    
    /**
     * Crée un carré représentant un thème avec sa couleur de fond et sa couleur de texte.
     *
     * @param theme le thème à représenter
     * @return un panneau représentant visuellement le thème
     */
    public static JPanel creerCarreTheme(Theme theme) {
        JPanel bordureCarreCouleur = new JPanel();
        bordureCarreCouleur.setLayout(new BorderLayout());
        bordureCarreCouleur.setBackground(Color.BLACK);
        bordureCarreCouleur.setOpaque(true);
        bordureCarreCouleur.setPreferredSize(new Dimension(22, 22));
        
        JPanel partieGauche = new JPanel();
        partieGauche.setPreferredSize(new Dimension(10, 20));
        partieGauche.setBackground(theme.getColor());
        partieGauche.setOpaque(true);
        
        JPanel partieDroite = new JPanel();
        partieDroite.setPreferredSize(new Dimension(10, 20));
        partieDroite.setBackground(theme.getTextColor());
        partieDroite.setOpaque(true);
        
        JPanel carreDivise = new JPanel();
        carreDivise.setLayout(new BorderLayout());
        carreDivise.setOpaque(false);
        carreDivise.add(partieGauche, BorderLayout.WEST);
        carreDivise.add(partieDroite, BorderLayout.EAST);
        
        JPanel paddingCarre = creerPanelAvecPaddingVertical(1, 1);
        paddingCarre.add(carreDivise, BorderLayout.CENTER);
        
        bordureCarreCouleur.add(paddingCarre, BorderLayout.CENTER);
        
        return bordureCarreCouleur;
    }
}
