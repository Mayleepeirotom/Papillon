package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import fr.sarahmaylee.papillon.ui.components.ThemeRadioButton;

/**
 * La classe <code>ThemeRadioItemListener</code> gère les événements de changement
 * d'état d'un bouton radio de thème pour mettre à jour son apparence.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ThemeRadioButton
 */
public class ThemeRadioItemListener implements ItemListener {
    
    /**
     * Le bouton radio de thème associé.
     */
    private ThemeRadioButton themeButton;
    
    /**
     * Constructeur de ThemeRadioItemListener.
     *
     * @param themeButton le bouton radio de thème associé
     */
    public ThemeRadioItemListener(ThemeRadioButton themeButton) {
        this.themeButton = themeButton;
    }
    
    /**
     * Traite le changement d'état du bouton radio.
     * Met à jour l'apparence du bouton selon son état de sélection.
     *
     * @param evenement l'événement de changement d'état
     */
    public void itemStateChanged(ItemEvent evenement) {
        this.themeButton.mettreAJourApparence();
    }
}
