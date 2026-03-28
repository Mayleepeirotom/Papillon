package fr.sarahmaylee.papillon.ui.components;

import javax.swing.JTextArea;
import fr.sarahmaylee.papillon.config.ApplicationConfig;

/**
 * La classe <code>ZoneContenuAvecLimiteLignes</code> représente une zone de texte
 * qui limite automatiquement le contenu à 4 lignes maximum, chaque ligne contenant
 * au maximum 50 points de code Unicode.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ApplicationConfig
 */
public class ZoneContenuAvecLimiteLignes extends JTextArea {
    
    
    /**
     * Constructeur de ZoneContenuAvecLimiteLignes.
     */
    public ZoneContenuAvecLimiteLignes() {
        super();
    }
    
    
    /**
     * Définit le texte de la zone en le formatant selon les contraintes.
     * Le texte est automatiquement tronqué à 4 lignes maximum et 50 caractères par ligne.
     *
     * @param texte le texte à définir
     */
    @Override
    public void setText(String texte) {
        if (texte == null) {
            texte = "";
        }
        
        String texteFormate = formaterTexteAvecLimiteLignes(texte);
        super.setText(texteFormate);
    }
    
    
    /**
     * Formate un texte en respectant les contraintes de nombre de lignes
     * et de longueur de ligne (en points de code Unicode).
     *
     * @param texte le texte à formater
     * @return le texte formaté selon les contraintes
     */
    private String formaterTexteAvecLimiteLignes(String texte) {
        if (texte == null || texte.isEmpty()) {
            return "";
        }
        
        String[] lignes = texte.split("\n", -1);
        String resultat = "";
        
        for (int i = 0; i < lignes.length && i < ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU; i++) {
            String ligne = lignes[i];
            
            while (ligne.length() > 0) {
                int longueur = ligne.codePointCount(0, ligne.length());
                
                if (longueur <= ApplicationConfig.LONGUEUR_MAX_LIGNE) {
                    resultat = resultat + ligne;
                    break;
                } else {
                    int indexFin = ligne.offsetByCodePoints(0, ApplicationConfig.LONGUEUR_MAX_LIGNE);
                    resultat = resultat + ligne.substring(0, indexFin);
                    ligne = ligne.substring(indexFin);
                    
                    if (i < ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU - 1) {
                        resultat = resultat + "\n";
                        i++;
                    } else {
                        break;
                    }
                }
            }
            
            if (i < lignes.length - 1 && i < ApplicationConfig.NOMBRE_MAX_LIGNES_CONTENU - 1) {
                resultat = resultat + "\n";
            }
        }
        
        return resultat;
    }
}

