package fr.sarahmaylee.papillon.ui.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sarahmaylee.papillon.ui.windows.MainWindow;

/**
 * La classe <code>MainWindowListener</code> gère les événements de clic
 * sur les boutons principaux de la fenêtre principale (Ajouter, Paramètres).
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see MainWindow
 */
public class MainWindowListener implements ActionListener {
    
    /**
     * Constante pour l'action d'ajout d'un rappel.
     */
    public static final int ACTION_ADD = 1;
    
    /**
     * Constante pour l'action d'ouverture des paramètres.
     */
    public static final int ACTION_SETTINGS = 2;
    
    /**
     * La fenêtre principale associée.
     */
    private MainWindow fenetrePrincipale;
    
    /**
     * L'action à effectuer lors du clic.
     */
    private int action;
    
    
    /**
     * Constructeur de MainWindowListener.
     *
     * @param fenetrePrincipale la fenêtre principale associée
     * @param action l'action à effectuer (ACTION_ADD ou ACTION_SETTINGS)
     */
    public MainWindowListener(MainWindow fenetrePrincipale, int action) {
        this.fenetrePrincipale = fenetrePrincipale;
        this.action = action;
    }
    
    /**
     * Traite l'événement de clic sur le bouton.
     *
     * @param evenement l'événement d'action
     */
    @Override
    public void actionPerformed(ActionEvent evenement) {
        switch (action) {
            case ACTION_ADD:
                fenetrePrincipale.showAddDialog();
                break;
            case ACTION_SETTINGS:
                fenetrePrincipale.showSettingsDialog();
                break;
        }
    }
}
