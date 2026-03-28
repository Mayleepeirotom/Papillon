package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 * La classe <code>BoutonImageHoverListener</code> gère les effets de survol
 * sur les boutons avec images. Elle change l'icône et agrandit le bouton
 * au survol de la souris.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see JButton
 */
public class BoutonImageHoverListener implements MouseListener {
    
    /**
     * Le bouton associé.
     */
    private JButton bouton;
    
    /**
     * Icône claire normale.
     */
    private ImageIcon iconeClair;
    
    /**
     * Icône sombre normale.
     */
    private ImageIcon iconeSombre;
    
    /**
     * Icône claire agrandie pour le survol.
     */
    private ImageIcon iconeClairAgrandie;
    
    /**
     * Icône sombre agrandie pour le survol.
     */
    private ImageIcon iconeSombreAgrandie;
    
    /**
     * Largeur originale du bouton.
     */
    private int largeurOriginale;
    
    /**
     * Hauteur originale du bouton.
     */
    private int hauteurOriginale;
    
    
    /**
     * Extrait le nom du fichier depuis un chemin complet.
     *
     * @param chemin le chemin complet du fichier
     * @return le nom du fichier sans le chemin
     */
    private String extraireNomFichier(String chemin) {
        int dernierSlash = chemin.lastIndexOf('/');
        if (dernierSlash >= 0) {
            return chemin.substring(dernierSlash + 1);
        }
        return chemin;
    }
    
    
    /**
     * Obtient le chemin de l'image sombre correspondant à l'image claire.
     *
     * @param cheminImageClair le chemin de l'image claire
     * @return le chemin de l'image sombre correspondante, ou null si aucune correspondance
     */
    private String obtenirCheminImageSombre(String cheminImageClair) {
        String nomFichier = extraireNomFichier(cheminImageClair);
        
        if (nomFichier.equals("BoutonEditClear.png")) {
            return cheminImageClair.replace("BoutonEditClear.png", "BoutonEditDark.png");
        }
        if (nomFichier.equals("BinClear.png")) {
            return cheminImageClair.replace("BinClear.png", "BinDark.png");
        }
        if (nomFichier.equals("UpClear.png")) {
            return cheminImageClair.replace("UpClear.png", "UpDark.png");
        }
        if (nomFichier.equals("DownClear.png")) {
            return cheminImageClair.replace("DownClear.png", "DownDark.png");
        }
        if (nomFichier.equals("AddClear.png")) {
            return cheminImageClair.replace("AddClear.png", "AddDark.png");
        }
        if (nomFichier.equals("SettingsClear.png")) {
            return cheminImageClair.replace("SettingsClear.png", "SettingsDark.png");
        }
        return null;
    }
    
    
    /**
     * Redimensionne une image selon les dimensions fournies.
     *
     * @param iconeOriginale l'icône originale à redimensionner
     * @param largeur la nouvelle largeur
     * @param hauteur la nouvelle hauteur
     * @return une nouvelle icône redimensionnée
     */
    private ImageIcon redimensionnerImage(ImageIcon iconeOriginale, int largeur, int hauteur) {
        Image image = iconeOriginale.getImage();
        Image imageRedimensionnee = image.getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
        return new ImageIcon(imageRedimensionnee);
    }
    
    
    /**
     * Constructeur de BoutonImageHoverListener.
     * Initialise les icônes claires et sombres, normales et agrandies.
     *
     * @param bouton le bouton associé
     * @param cheminImageClair le chemin de l'image claire
     */
    public BoutonImageHoverListener(JButton bouton, String cheminImageClair) {
        this.bouton = bouton;
        ImageIcon iconeClairOriginale = new ImageIcon(cheminImageClair);
        
        String nomFichier = extraireNomFichier(cheminImageClair);
        boolean estFleche = nomFichier.equals("UpClear.png") || 
                           nomFichier.equals("DownClear.png") ||
                           nomFichier.equals("UpDark.png") ||
                           nomFichier.equals("DownDark.png");
        boolean estAddOuSettings = nomFichier.equals("AddClear.png") ||
                                  nomFichier.equals("AddDark.png") ||
                                  nomFichier.equals("SettingsClear.png") ||
                                  nomFichier.equals("SettingsDark.png");
        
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
        
        this.largeurOriginale = largeur;
        this.hauteurOriginale = hauteur;
        
        this.iconeClair = redimensionnerImage(iconeClairOriginale, largeur, hauteur);
        
        int largeurAgrandie = (int)(largeur * 1.12);
        int hauteurAgrandie = (int)(hauteur * 1.12);
        this.iconeClairAgrandie = redimensionnerImage(iconeClairOriginale, largeurAgrandie, hauteurAgrandie);
        
        String cheminImageSombre = obtenirCheminImageSombre(cheminImageClair);
        if (cheminImageSombre != null) {
            ImageIcon iconeSombreOriginale = new ImageIcon(cheminImageSombre);
            this.iconeSombre = redimensionnerImage(iconeSombreOriginale, largeur, hauteur);
            this.iconeSombreAgrandie = redimensionnerImage(iconeSombreOriginale, largeurAgrandie, hauteurAgrandie);
        } else {
            this.iconeSombre = null;
            this.iconeSombreAgrandie = null;
        }
    }
    
    
    /**
     * Méthode appelée lorsque la souris entre dans la zone du bouton.
     * Change l'icône pour la version sombre agrandie si disponible.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseEntered(MouseEvent evenement) {
        if (this.iconeSombreAgrandie != null) {
            this.bouton.setIcon(this.iconeSombreAgrandie);
            int largeurAgrandie = (int)(this.largeurOriginale * 1.12);
            int hauteurAgrandie = (int)(this.hauteurOriginale * 1.12);
            this.bouton.setPreferredSize(new Dimension(largeurAgrandie, hauteurAgrandie));
            this.bouton.setMinimumSize(new Dimension(largeurAgrandie, hauteurAgrandie));
            this.bouton.setMaximumSize(new Dimension(largeurAgrandie, hauteurAgrandie));
        } else if (this.iconeClairAgrandie != null) {
            this.bouton.setIcon(this.iconeClairAgrandie);
            int largeurAgrandie = (int)(this.largeurOriginale * 1.12);
            int hauteurAgrandie = (int)(this.hauteurOriginale * 1.12);
            this.bouton.setPreferredSize(new Dimension(largeurAgrandie, hauteurAgrandie));
            this.bouton.setMinimumSize(new Dimension(largeurAgrandie, hauteurAgrandie));
            this.bouton.setMaximumSize(new Dimension(largeurAgrandie, hauteurAgrandie));
        }
    }
    
    
    /**
     * Méthode appelée lorsque la souris sort de la zone du bouton.
     * Restaure l'icône claire normale et la taille originale.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseExited(MouseEvent evenement) {
        if (this.iconeClair != null) {
            this.bouton.setIcon(this.iconeClair);
            this.bouton.setPreferredSize(new Dimension(this.largeurOriginale, this.hauteurOriginale));
            this.bouton.setMinimumSize(new Dimension(this.largeurOriginale, this.hauteurOriginale));
            this.bouton.setMaximumSize(new Dimension(this.largeurOriginale, this.hauteurOriginale));
        }
    }
    
    
    /**
     * Méthode appelée lors d'un clic de souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseClicked(MouseEvent evenement) {
    }
    
    
    /**
     * Méthode appelée lors d'un appui sur le bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mousePressed(MouseEvent evenement) {
    }
    
    
    /**
     * Méthode appelée lors d'un relâchement du bouton de la souris (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseReleased(MouseEvent evenement) {
    }
}
