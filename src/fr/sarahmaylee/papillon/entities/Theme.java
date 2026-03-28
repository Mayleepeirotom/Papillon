package fr.sarahmaylee.papillon.entities;

import java.awt.Color;

/**
 * La classe <code>Theme</code> représente un thème de couleur pour les rappels.
 * Un thème contient une couleur de fond et une couleur de texte.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class Theme {
    
    /**
     * Identifiant unique du thème dans la base de données.
     */
    private int identifiant;
    
    /**
     * Couleur de fond du thème.
     */
    private Color couleur;
    
    /**
     * Couleur de texte du thème.
     */
    private Color couleurTexte;
    
    /**
     * Constructeur complet d'un thème.
     *
     * @param identifiant l'identifiant unique du thème
     * @param couleur la couleur de fond du thème
     * @param couleurTexte la couleur de texte du thème
     */
    public Theme(int identifiant, Color couleur, Color couleurTexte) {
        this.identifiant = identifiant;
        this.couleur = couleur;
        this.couleurTexte = couleurTexte;
    }
    
    /**
     * Constructeur d'un thème avec couleur de fond uniquement (texte noir par défaut).
     *
     * @param identifiant l'identifiant unique du thème
     * @param couleur la couleur de fond du thème
     */
    public Theme(int identifiant, Color couleur) {
        this(identifiant, couleur, Color.BLACK);
    }
    
    /**
     * Constructeur d'un nouveau thème sans identifiant (pour création).
     *
     * @param couleur la couleur de fond du thème
     * @param couleurTexte la couleur de texte du thème
     */
    public Theme(Color couleur, Color couleurTexte) {
        this(-1, couleur, couleurTexte);
    }
    
    /**
     * Renvoie l'identifiant unique du thème.
     *
     * @return l'identifiant unique du thème
     */
    public int getId() {
        return this.identifiant;
    }
    
    /**
     * Modifie l'identifiant unique du thème.
     *
     * @param identifiant le nouvel identifiant unique du thème
     */
    public void setId(int identifiant) {
        this.identifiant = identifiant;
    }
    
    /**
     * Renvoie la couleur de fond du thème.
     *
     * @return la couleur de fond du thème
     */
    public Color getColor() {
        return this.couleur;
    }
    
    /**
     * Modifie la couleur de fond du thème.
     *
     * @param couleur la nouvelle couleur de fond du thème
     */
    public void setColor(Color couleur) {
        this.couleur = couleur;
    }
    
    /**
     * Renvoie la couleur de texte du thème.
     *
     * @return la couleur de texte du thème
     */
    public Color getTextColor() {
        return this.couleurTexte;
    }
    
    /**
     * Modifie la couleur de texte du thème.
     *
     * @param couleurTexte la nouvelle couleur de texte du thème
     */
    public void setTextColor(Color couleurTexte) {
        this.couleurTexte = couleurTexte;
    }
    
    /**
     * Renvoie une représentation textuelle du thème (code RGB de la couleur de fond).
     *
     * @return une chaîne représentant le code RGB de la couleur de fond
     */
    @Override
    public String toString() {
        return String.format("RGB(%d,%d,%d)", 
            this.couleur.getRed(),
            this.couleur.getGreen(),
            this.couleur.getBlue());
    }
}
