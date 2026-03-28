package fr.sarahmaylee.papillon.config;

/**
 * La classe <code>ApplicationConfig</code> contient toutes les constantes de configuration
 * de l'application Papillon.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class ApplicationConfig {
    
    /**
     * Longueur maximale du titre d'un rappel en points de code Unicode.
     */
    public static final int LONGUEUR_MAX_TITRE = 50;
    
    /**
     * Nombre maximum de lignes pour le contenu d'un rappel.
     */
    public static final int NOMBRE_MAX_LIGNES_CONTENU = 4;
    
    /**
     * Longueur maximale d'une ligne de contenu en points de code Unicode.
     */
    public static final int LONGUEUR_MAX_LIGNE = 50;
    
    /**
     * Longueur maximale totale du contenu (nombre de lignes * longueur par ligne).
     */
    public static final int LONGUEUR_MAX_CONTENU = NOMBRE_MAX_LIGNES_CONTENU * LONGUEUR_MAX_LIGNE;
    
    /**
     * Nombre minimum de themes requis dans l'application.
     */
    public static final int NOMBRE_MIN_THEMES = 5;
    
    /**
     * Largeur par défaut de la fenêtre principale en pixels.
     */
    public static final int LARGEUR_FENETRE_DEFAUT = 350;
    
    /**
     * Hauteur par défaut de la fenêtre principale en pixels.
     */
    public static final int HAUTEUR_FENETRE_DEFAUT = 500;
    
    /**
     * Position X par défaut de la fenêtre principale (-1 pour centré).
     */
    public static final int POSITION_X_FENETRE_DEFAUT = -1; 
    
    /**
     * Position Y par défaut de la fenêtre principale en pixels.
     */
    public static final int POSITION_Y_FENETRE_DEFAUT = 50;
    
    /**
     * Largeur de la bordure des cartes de rappel en pixels.
     */
    public static final int LARGEUR_BORDURE_CARTE = 3;
    
    /**
     * Hauteur minimale d'une carte de rappel en pixels.
     */
    public static final int HAUTEUR_MIN_CARTE = 40;
    
    /**
     * Marge intérieure des cartes de rappel en pixels.
     */
    public static final int MARGE_INTERIEURE_CARTE = 8;
    
    /**
     * Espacement entre les composants en pixels.
     */
    public static final int ESPACEMENT_COMPOSANTS = 5;
    
    /**
     * Taille de police par défaut en points.
     */
    public static final int TAILLE_POLICE_DEFAUT = 12;
    
    /**
     * Nom de la police par défaut.
     */
    public static final String NOM_POLICE_DEFAUT = "SansSerif";
    
    /**
     * Opacité de la fenêtre principale (entre 0.0 et 1.0).
     */
    public static final float OPACITE_FENETRE = 0.95f;
    
    /**
     * Titre de l'application.
     */
    public static final String TITRE_APPLICATION = "Papillon";
    
    /**
     * Version de l'application.
     */
    public static final String VERSION_APPLICATION = "1.0";
    
    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private ApplicationConfig() {
    }
}

