package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import fr.sarahmaylee.papillon.ui.dialogs.ThemeEditorDialog;

/**
 * La classe <code>ThemePaletteListener</code> gère les événements de clic
 * sur les boutons de couleur dans les palettes de la boîte de dialogue d'édition de thème.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ThemeEditorDialog
 */
public class ThemePaletteListener implements ActionListener {
    
    /**
     * La boîte de dialogue d'édition de thème associée.
     */
    private ThemeEditorDialog dialogue;
    
    /**
     * La cible de la palette ("BG" pour fond, "TEXT" pour texte).
     */
    private String cible; 
    
    /**
     * Constructeur de ThemePaletteListener.
     *
     * @param dialogue la boîte de dialogue d'édition de thème
     * @param cible la cible de la palette ("BG" ou "TEXT")
     */
    public ThemePaletteListener(ThemeEditorDialog dialogue, String cible) {
        this.dialogue = dialogue;
        this.cible = cible;
    }
    
    /**
     * Traite l'événement de clic sur un bouton de couleur.
     * Met à jour la couleur sélectionnée selon la cible.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        JButton source = (JButton) evenement.getSource();
        Color couleur = source.getBackground();
        
        if ("BG".equals(cible)) {
            dialogue.setSelectedColor(couleur);
        } else if ("TEXT".equals(cible)) {
            dialogue.setSelectedTextColor(couleur);
        }
        
        dialogue.mettreAJourApercus();
    }
}
