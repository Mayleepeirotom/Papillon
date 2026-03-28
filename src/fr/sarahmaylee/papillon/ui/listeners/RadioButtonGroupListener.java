package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JRadioButton;

import fr.sarahmaylee.papillon.ui.components.RadioButtonGroup;

/**
 * La classe <code>RadioButtonGroupListener</code> gère les événements de clic
 * sur un bouton radio dans un groupe de boutons radio.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see RadioButtonGroup
 */
public class RadioButtonGroupListener implements ActionListener {
    
    /**
     * Le groupe de boutons radio associé.
     */
    private RadioButtonGroup groupe;
    
    /**
     * Le bouton radio associé.
     */
    private JRadioButton bouton;
    
    /**
     * Constructeur de RadioButtonGroupListener.
     *
     * @param groupe le groupe de boutons radio
     * @param bouton le bouton radio associé
     */
    public RadioButtonGroupListener(RadioButtonGroup groupe, JRadioButton bouton) {
        this.groupe = groupe;
        this.bouton = bouton;
    }
    
    /**
     * Traite l'événement de clic sur le bouton radio.
     * Sélectionne ce bouton dans le groupe.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        this.groupe.selectionnerBouton(this.bouton);
    }
}
