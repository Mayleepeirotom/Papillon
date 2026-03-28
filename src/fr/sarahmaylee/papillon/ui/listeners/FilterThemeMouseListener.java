package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JPanel;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;
import fr.sarahmaylee.papillon.utils.Settings;

/**
 * La classe <code>FilterThemeMouseListener</code> gère les événements de clic
 * sur un carré de thème pour le filtrer ou le retirer du filtre.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDialog
 * @see Theme
 */
public class FilterThemeMouseListener implements MouseListener {
    
    /**
     * La boîte de dialogue de paramètres associée.
     */
    private SettingsDialog dialogue;
    
    /**
     * Le thème associé à ce listener.
     */
    private Theme theme;
    
    /**
     * Le panneau représentant le carré de thème.
     */
    private JPanel carreTheme;
    
    /**
     * Constructeur de FilterThemeMouseListener.
     *
     * @param dialogue la boîte de dialogue de paramètres
     * @param theme le thème associé
     * @param carreTheme le panneau représentant le carré de thème
     */
    public FilterThemeMouseListener(SettingsDialog dialogue, Theme theme, JPanel carreTheme) {
        this.dialogue = dialogue;
        this.theme = theme;
        this.carreTheme = carreTheme;
    }
    
    /**
     * Méthode appelée lors d'un clic sur le carré de thème.
     * Bascule l'état du filtre et met à jour la bordure visuelle.
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseClicked(MouseEvent evenement) {
        Settings parametres = Settings.getInstance();
        int[] themesFiltres = parametres.getFilteredThemeIds();
        boolean estActuellementFiltre = false;
        for (int idFiltre : themesFiltres) {
            if (this.theme.getId() == idFiltre) {
                estActuellementFiltre = true;
                break;
            }
        }
        
        boolean nouveauEtat = !estActuellementFiltre;
        this.dialogue.mettreAJourFiltreTheme(this.theme.getId(), nouveauEtat);
        
        if (nouveauEtat) {
            this.carreTheme.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(50, 200, 50), 2));
        } else {
            this.carreTheme.setBorder(javax.swing.BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        }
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
    
    /**
     * Méthode appelée lorsque la souris entre dans la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseEntered(MouseEvent evenement) {
    }
    
    /**
     * Méthode appelée lorsque la souris sort de la zone (non utilisée).
     *
     * @param evenement l'événement de souris
     */
    @Override
    public void mouseExited(MouseEvent evenement) {
    }
}
