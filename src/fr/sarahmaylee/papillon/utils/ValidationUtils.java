package fr.sarahmaylee.papillon.utils;

import javax.swing.JLabel;
import javax.swing.JTextArea;

import fr.sarahmaylee.papillon.config.ApplicationConfig;

/**
 * La classe <code>ValidationUtils</code> fournit des méthodes utilitaires
 * pour valider les titres et contenus des rappels selon les contraintes de l'application.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ApplicationConfig
 */
public class ValidationUtils {
    
    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private ValidationUtils() {
    }
    
    /**
     * Vérifie si un titre est valide selon les contraintes de l'application.
     * Un titre valide doit :
     * - ne pas être vide
     * - contenir au maximum 50 points de code Unicode
     * - ne pas contenir de saut de ligne
     * - contenir au moins une lettre ou un chiffre
     *
     * @param titre le titre à valider
     * @return true si le titre est valide, false sinon
     */
    public static boolean isValidTitle(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            return false;
        }
        
        int longueur = titre.codePointCount(0, titre.length());
        if (longueur > ApplicationConfig.LONGUEUR_MAX_TITRE) {
            return false;
        }
        
        if (titre.contains("\n") || titre.contains("\r")) {
            return false;
        }
        
        boolean contientLettreOuChiffre = false;
        int index = 0;
        while (index < titre.length()) {
            int codePoint = titre.codePointAt(index);
            if (Character.isLetterOrDigit(codePoint)) {
                contientLettreOuChiffre = true;
                break;
            }
            index += Character.charCount(codePoint);
        }
        
        return contientLettreOuChiffre;
    }
    
    /**
     * Vérifie si un contenu est valide selon les contraintes de l'application.
     * Un contenu valide doit :
     * - contenir au maximum 4 lignes
     * - chaque ligne doit contenir au maximum 50 points de code Unicode
     * - peut être vide
     *
     * @param contenu le contenu à valider
     * @return true si le contenu est valide, false sinon
     */
    public static boolean isValidContent(String contenu) {
        if (contenu == null || contenu.isEmpty()) {
            return true; // contenu peut etre vide
        }
        
        String[] lignes = contenu.split("\n", -1);
        
        if (lignes.length > ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU) {
                return false;
        }
        
        for (String ligne : lignes) {
            int longueur = ligne.codePointCount(0, ligne.length());
            if (longueur > ApplicationConfig.LONGUEUR_MAX_LIGNE) {
                return false;
            }
        }
        
        return true;
    }
    
    
    /**
     * Tronque un titre à la longueur maximale autorisée en préservant les points de code Unicode.
     *
     * @param titre le titre à tronquer
     * @return le titre tronqué ou le titre original s'il est déjà valide
     */
    public static String truncateTitle(String titre) {
        if (titre == null) {
            return "";
        }
        
        int longueur = titre.codePointCount(0, titre.length());
        if (longueur <= ApplicationConfig.LONGUEUR_MAX_TITRE) {
            return titre;
        }
        
        int indexFin = titre.offsetByCodePoints(0, ApplicationConfig.LONGUEUR_MAX_TITRE);
        return titre.substring(0, indexFin);
    }
    
    /**
     * Tronque une ligne à la longueur maximale autorisée en préservant les points de code Unicode.
     *
     * @param ligne la ligne à tronquer
     * @return la ligne tronquée ou la ligne originale si elle est déjà valide
     */
    public static String truncateLine(String ligne) {
        if (ligne == null) {
            return "";
        }
        
        int longueur = ligne.codePointCount(0, ligne.length());
        if (longueur <= ApplicationConfig.LONGUEUR_MAX_LIGNE) {
            return ligne;
        }
        
        int indexFin = ligne.offsetByCodePoints(0, ApplicationConfig.LONGUEUR_MAX_LIGNE);
        return ligne.substring(0, indexFin);
    }
    
    /**
     * Compte le nombre de points de code Unicode dans un texte.
     *
     * @param texte le texte dont on veut compter les points de code
     * @return le nombre de points de code Unicode (0 si le texte est null)
     */
    public static int countCodePoints(String texte) {
        if (texte == null) {
            return 0;
        }
        return texte.codePointCount(0, texte.length());
    }
    
    /**
     * Renvoie le message d'erreur pour un titre invalide.
     *
     * @return le message d'erreur décrivant les contraintes du titre
     */
    public static String getTitleErrorMessage() {
        return "Le titre doit contenir entre 1 et " + ApplicationConfig.LONGUEUR_MAX_TITRE + 
               " caractères,\nne pas contenir de saut de ligne,\net contenir au moins une lettre ou un chiffre.";
    }
    
    
    /**
     * Renvoie le message d'erreur pour un contenu invalide.
     *
     * @return le message d'erreur décrivant les contraintes du contenu
     */
    public static String getContentErrorMessage() {
        return "Le contenu ne doit pas dépasser " + ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU + 
               " lignes,\nchaque ligne ne devant pas dépasser " + ApplicationConfig.LONGUEUR_MAX_LIGNE + 
               " caractères.";
    }
    
    
    /**
     * Valide un titre et un contenu, et affiche les messages d'erreur dans les zones de texte fournies.
     *
     * @param titre le titre à valider
     * @param contenu le contenu à valider
     * @param labelErreurTitre la zone de texte pour afficher l'erreur du titre
     * @param labelErreurContenu la zone de texte pour afficher l'erreur du contenu
     * @return true si le titre et le contenu sont valides, false sinon
     */
    public static boolean validerTitreEtContenu(String titre, String contenu, 
                                                 JTextArea labelErreurTitre, 
                                                 JTextArea labelErreurContenu) {
        boolean titreValide = isValidTitle(titre);
        if (!titreValide) {
            labelErreurTitre.setText(getTitleErrorMessage());
            labelErreurTitre.setVisible(true);
        } else {
            labelErreurTitre.setVisible(false);
        }
        
        boolean contenuValide = isValidContent(contenu);
        if (!contenuValide) {
            labelErreurContenu.setText(getContentErrorMessage());
            labelErreurContenu.setVisible(true);
        } else {
            labelErreurContenu.setVisible(false);
        }
        
        return titreValide && contenuValide;
    }
}

