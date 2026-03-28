package fr.sarahmaylee.papillon.ui.panels;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.sql.SQLException;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.listeners.CardMouseListener;
import fr.sarahmaylee.papillon.ui.listeners.DeleteButtonListener;
import fr.sarahmaylee.papillon.ui.listeners.EditButtonListener;
import fr.sarahmaylee.papillon.ui.listeners.MoveButtonListener;
import fr.sarahmaylee.papillon.ui.components.ReminderCard;
import fr.sarahmaylee.papillon.ui.windows.MainWindow;
import fr.sarahmaylee.papillon.utils.Settings;

/**
 * La classe <code>ReminderListPanel</code> représente le panneau principal
 * affichant la liste des cartes de rappels. Il gère le chargement, le filtrage
 * et l'affichage des rappels, ainsi que l'ouverture/fermeture des cartes.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see ReminderCard
 * @see MainWindow
 */
public class ReminderListPanel extends JPanel {
    
    /**
     * Panneau contenant les cartes de rappels.
     */
    private JPanel panelCartes;
    
    /**
     * Panneau de défilement pour la liste des cartes.
     */
    private JScrollPane scrollPane;
    
    /**
     * La fenêtre principale de l'application.
     */
    private MainWindow fenetrePrincipale;
    
    /**
     * Service pour gérer les rappels.
     */
    private ReminderService serviceRappel;
    
    /**
     * La carte actuellement ouverte (affiche son contenu).
     */
    private ReminderCard carteOuverte;
    
    /**
     * Constructeur de ReminderListPanel.
     * Initialise le panneau et configure le défilement.
     *
     * @param fenetrePrincipale la fenêtre principale de l'application
     * @param serviceRappel le service pour gérer les rappels
     */
    public ReminderListPanel(MainWindow fenetrePrincipale, ReminderService serviceRappel) {
        this.fenetrePrincipale = fenetrePrincipale;
        this.serviceRappel = serviceRappel;
        
        JPanel panelExterne = new JPanel();
        panelExterne.setLayout(new BorderLayout());
        panelExterne.setOpaque(false);
        
        JPanel panelPadding = new JPanel();
        panelPadding.setLayout(new BorderLayout());
        panelPadding.setOpaque(false);
        
        JPanel paddingNord = new JPanel();
        paddingNord.setPreferredSize(new Dimension(0, 4));
        paddingNord.setOpaque(false);
        
        panelPadding.add(paddingNord, BorderLayout.NORTH);
        
        this.panelCartes = new JPanel();
        this.panelCartes.setLayout(new BorderLayout());
        
        this.scrollPane = new JScrollPane(this.panelCartes);
        this.scrollPane.setBorder(null);
        this.scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        this.scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0));
        this.scrollPane.getVerticalScrollBar().setVisible(false);
        this.scrollPane.setWheelScrollingEnabled(true);
        
        panelPadding.add(this.scrollPane, BorderLayout.CENTER);
        panelExterne.add(panelPadding, BorderLayout.CENTER);
        
        this.setLayout(new BorderLayout());
        this.setOpaque(false);
        this.add(panelExterne, BorderLayout.CENTER);
    }
    
    
    /**
     * Charge et affiche tous les rappels, en appliquant les filtres de thème.
     *
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void loadReminders() throws SQLException {
        this.panelCartes.removeAll();
        this.carteOuverte = null;
        
        Reminder[] rappels = this.serviceRappel.getAllReminders();
        
        Settings parametres = Settings.getInstance();
        int[] themesFiltres = parametres.getFilteredThemeIds();
        
        Reminder[] rappelsFiltres;
        if (themesFiltres.length == 0) {
            rappelsFiltres = rappels;
        } else {
            // Compter d'abord pour créer un tableau de la bonne taille
            int nombreFiltres = 0;
            for (int i = 0; i < rappels.length; i++) {
                Reminder rappel = rappels[i];
                Theme theme = rappel.getTheme();
                if (theme != null) {
                    int idTheme = theme.getId();
                    for (int j = 0; j < themesFiltres.length; j++) {
                        if (themesFiltres[j] == idTheme) {
                            nombreFiltres++;
                            break;
                        }
                    }
                }
            }
            
            // Remplir le tableau filtré (éviter double appel getTheme())
            rappelsFiltres = new Reminder[nombreFiltres];
            int indexFiltre = 0;
            for (int i = 0; i < rappels.length; i++) {
                Reminder rappel = rappels[i];
                Theme theme = rappel.getTheme();
                if (theme != null) {
                    int idTheme = theme.getId();
                    for (int j = 0; j < themesFiltres.length; j++) {
                        if (themesFiltres[j] == idTheme) {
                            rappelsFiltres[indexFiltre] = rappel;
                            indexFiltre++;
                            break;
                        }
                    }
                }
            }
        }
        
        if (rappelsFiltres.length == 0) {
            this.panelCartes.revalidate();
            this.panelCartes.repaint();
            return;
        }
        
        JPanel panelActuel = this.panelCartes;
        
        for (int index = 0; index < rappelsFiltres.length; index++) {
            Reminder rappel = rappelsFiltres[index];
            ReminderCard carte = new ReminderCard(rappel);
            
            CardMouseListener listenerSouris = new CardMouseListener(carte, this);
            carte.addMouseListener(listenerSouris);
            carte.ajouterListenerSurComposantsEnfants(listenerSouris);
            
            EditButtonListener listenerEdition = new EditButtonListener(carte, this.fenetrePrincipale, this.serviceRappel);
            carte.getEditButton().addActionListener(listenerEdition);
            
            DeleteButtonListener listenerSuppression = new DeleteButtonListener(carte, this.fenetrePrincipale, this.serviceRappel);
            carte.getDeleteButton().addActionListener(listenerSuppression);
            
            MoveButtonListener listenerMonter = new MoveButtonListener(carte, this.fenetrePrincipale, this.serviceRappel, true);
            carte.getUpButton().addActionListener(listenerMonter);
            
            MoveButtonListener listenerDescendre = new MoveButtonListener(carte, this.fenetrePrincipale, this.serviceRappel, false);
            carte.getDownButton().addActionListener(listenerDescendre);
            
            if (index == 0) {
                carte.getUpButton().setEnabled(false);
            }
            if (index == rappelsFiltres.length - 1) {
                carte.getDownButton().setEnabled(false);
            }
            
            panelActuel.add(carte, BorderLayout.NORTH);
            
            if (index < rappelsFiltres.length - 1) {
                JPanel panelIntermediaire = new JPanel();
                panelIntermediaire.setLayout(new BorderLayout());
                panelIntermediaire.setOpaque(false);
                
                JPanel espaceur = new JPanel();
                espaceur.setPreferredSize(new Dimension(0, 6));
                espaceur.setOpaque(false);
                panelIntermediaire.add(espaceur, BorderLayout.NORTH);
                
                JPanel panelSuivant = new JPanel();
                panelSuivant.setLayout(new BorderLayout());
                panelSuivant.setOpaque(false);
                panelIntermediaire.add(panelSuivant, BorderLayout.CENTER);
                
                panelActuel.add(panelIntermediaire, BorderLayout.CENTER);
                panelActuel = panelSuivant;
            }
        }
        
        this.panelCartes.revalidate();
        this.panelCartes.repaint();
    }
    
    
    /**
     * Vide le panneau en supprimant toutes les cartes.
     */
    public void clear() {
        this.panelCartes.removeAll();
        this.carteOuverte = null;
        this.panelCartes.revalidate();
        this.panelCartes.repaint();
    }
    
    /**
     * Méthode appelée lorsqu'une carte est ouverte.
     * Ferme la carte précédemment ouverte si nécessaire.
     *
     * @param carte la carte qui vient d'être ouverte
     */
    public void onCardOpened(ReminderCard carte) {
        if (this.carteOuverte != null && this.carteOuverte != carte && this.carteOuverte.isContentVisible()) {
            this.carteOuverte.closeContent();
        }
        this.carteOuverte = carte;
    }
    
    /**
     * Méthode appelée lorsqu'une carte est fermée.
     *
     * @param carte la carte qui vient d'être fermée
     */
    public void onCardClosed(ReminderCard carte) {
        if (this.carteOuverte == carte) {
            this.carteOuverte = null;
        }
    }
    
    /**
     * Échange visuellement deux cartes dans le panneau sans recharger depuis la base de données.
     * Cette méthode est optimisée pour réduire la latence lors du déplacement.
     * Les rangs dans les objets Reminder doivent déjà être mis à jour avant l'appel.
     *
     * @param idRappel1 l'identifiant du premier rappel
     * @param idRappel2 l'identifiant du deuxième rappel
     */
    public void echangerCartes(int idRappel1, int idRappel2) {
        ReminderCard carte1 = trouverCarte(idRappel1);
        ReminderCard carte2 = trouverCarte(idRappel2);
        
        if (carte1 == null || carte2 == null) {
            return;
        }
        
        // Les rangs ont déjà été échangés dans MoveButtonListener, on ne les touche pas ici
        
        // Trouver les conteneurs parents (toujours des JPanel dans notre structure)
        Component parent1 = carte1.getParent();
        Component parent2 = carte2.getParent();
        
        if (parent1 == null || parent2 == null) {
            return;
        }
        
        // Caster directement en JPanel (on sait que c'est toujours un JPanel dans notre structure)
        JPanel panel1 = (JPanel) parent1;
        JPanel panel2 = (JPanel) parent2;
        
        // Retirer les cartes
        panel1.remove(carte1);
        panel2.remove(carte2);
        
        // Réinsérer aux nouvelles positions (toutes les cartes utilisent BorderLayout.NORTH)
        panel1.add(carte2, BorderLayout.NORTH);
        panel2.add(carte1, BorderLayout.NORTH);
        
        // Mettre à jour les boutons monter/descendre
        mettreAJourBoutonsDeplacement();
        
        // Rafraîchir l'affichage
        this.panelCartes.revalidate();
        this.panelCartes.repaint();
    }
    
    /**
     * Trouve une carte par son identifiant (méthode publique pour les listeners).
     *
     * @param idRappel l'identifiant du rappel recherché
     * @return la carte trouvée ou null si aucune carte ne correspond
     */
    public ReminderCard trouverCarteParId(int idRappel) {
        return trouverCarte(idRappel);
    }
    
    /**
     * Trouve le voisin visible d'une carte dans la liste filtrée.
     * 
     * @param idRappel l'identifiant du rappel
     * @param monter true pour trouver le voisin au-dessus, false pour trouver le voisin en-dessous
     * @return l'identifiant du voisin visible ou -1 si aucun voisin n'est trouvé
     */
    public int trouverVoisinVisible(int idRappel, boolean monter) {
        ReminderCard[] cartes = obtenirToutesLesCartes();
        
        if (cartes.length == 0) {
            return -1;
        }
        
        // Trouver l'index de la carte actuelle
        int indexActuel = -1;
        for (int i = 0; i < cartes.length; i++) {
            if (cartes[i].getReminder().getId() == idRappel) {
                indexActuel = i;
                break;
            }
        }
        
        if (indexActuel == -1) {
            return -1;
        }
        
        // Calculer l'index du voisin
        int indexVoisin = monter ? indexActuel - 1 : indexActuel + 1;
        
        if (indexVoisin < 0 || indexVoisin >= cartes.length) {
            return -1;
        }
        
        return cartes[indexVoisin].getReminder().getId();
    }
    
    /**
     * Trouve une carte de rappel par son identifiant dans le panneau.
     *
     * @param idRappel l'identifiant du rappel recherché
     * @return la carte trouvée ou null si aucune carte ne correspond
     */
    private ReminderCard trouverCarte(int idRappel) {
        return trouverCarteRecursif(this.panelCartes, idRappel);
    }
    
    /**
     * Recherche d'une carte dans un panneau.
     *
     * @param panneau le panneau à parcourir
     * @param idRappel l'identifiant du rappel recherché
     * @return la carte trouvée ou null si aucune carte ne correspond
     */
    private ReminderCard trouverCarteRecursif(JPanel panneau, int idRappel) {
        Component[] composants = panneau.getComponents();
        for (int i = 0; i < composants.length; i++) {
            Component composant = composants[i];
            
            // Essayer de caster en ReminderCard
            try {
                ReminderCard carte = (ReminderCard) composant;
                if (carte.getReminder().getId() == idRappel) {
                    return carte;
                }
            } catch (ClassCastException e) {
                // Si c'est pas une ReminderCard, essayer comme JPanel
                try {
                    JPanel sousPanneau = (JPanel) composant;
                    ReminderCard resultat = trouverCarteRecursif(sousPanneau, idRappel);
                    if (resultat != null) {
                        return resultat;
                    }
                } catch (ClassCastException e2) {
                    // ni une ReminderCard ni un JPanel, continuer
                }
            }
        }
        return null;
    }
    
    /**
     * Met à jour l'état des boutons monter/descendre pour toutes les cartes.
     * Utilise la position dans la liste filtrée (index) plutôt que le rang.
     */
    private void mettreAJourBoutonsDeplacement() {
        ReminderCard[] cartes = obtenirToutesLesCartes();
        
        if (cartes.length == 0) {
            return;
        }
        
        // Réactiver tous les boutons d'abord
        for (int i = 0; i < cartes.length; i++) {
            cartes[i].getUpButton().setEnabled(true);
            cartes[i].getDownButton().setEnabled(true);
        }
        
        // Désactiver selon la position dans la liste (index)
        // La première carte (index 0) ne peut pas monter
        cartes[0].getUpButton().setEnabled(false);
        
        // La dernière carte ne peut pas descendre
        cartes[cartes.length - 1].getDownButton().setEnabled(false);
    }
    
    /**
     * Récupère toutes les cartes dans l'ordre d'affichage.
     *
     * @return un tableau contenant toutes les cartes dans l'ordre
     */
    private ReminderCard[] obtenirToutesLesCartes() {
        int nombreCartes = compterCartesRecursif(this.panelCartes);
        ReminderCard[] cartes = new ReminderCard[nombreCartes];
        int index = 0;
        collecterCartesRecursif(this.panelCartes, cartes, index);
        return cartes;
    }
    
    /**
     * Compte le nombre de cartes dans un panneau.
     *
     * @param panneau le panneau à parcourir
     * @return le nombre de cartes trouvées
     */
    private int compterCartesRecursif(JPanel panneau) {
        int nombre = 0;
        Component[] composants = panneau.getComponents();
        for (int i = 0; i < composants.length; i++) {
            Component composant = composants[i];
            
            // Essayer de caster en ReminderCard
            try {
                ReminderCard carte = (ReminderCard) composant;
                nombre++;
                // Utiliser la variable pour éviter le warning
                if (carte != null) {
                    // Le cast a réussi
                }
            } catch (ClassCastException e) {
                // Ce n'est pas une ReminderCard, essayer comme JPanel
                try {
                    JPanel sousPanneau = (JPanel) composant;
                    nombre += compterCartesRecursif(sousPanneau);
                } catch (ClassCastException e2) {
                    // Ce n'est ni une ReminderCard ni un JPanel, continuer
                }
            }
        }
        return nombre;
    }
    
    /**
     * Collecte récursivement toutes les cartes dans un panneau.
     * Parcourt dans l'ordre visuel BorderLayout : NORTH, CENTER, SOUTH, EAST, WEST.
     *
     * @param panneau le panneau à parcourir
     * @param cartes le tableau où stocker les cartes trouvées
     * @param index l'index actuel dans le tableau
     * @return le nouvel index après ajout des cartes
     */
    private int collecterCartesRecursif(JPanel panneau, ReminderCard[] cartes, int index) {
        // Si le panneau utilise BorderLayout, parcourir dans l'ordre visuel
        try {
            BorderLayout layout = (BorderLayout) panneau.getLayout();
            
            // Parcourir dans l'ordre : NORTH, CENTER, SOUTH, EAST, WEST
            Component[] zones = {
                layout.getLayoutComponent(BorderLayout.NORTH),
                layout.getLayoutComponent(BorderLayout.CENTER),
                layout.getLayoutComponent(BorderLayout.SOUTH),
                layout.getLayoutComponent(BorderLayout.EAST),
                layout.getLayoutComponent(BorderLayout.WEST) };
            
            for (int i = 0; i < zones.length; i++) {
                Component composant = zones[i];
                if (composant != null) {
                    index = traiterComposant(composant, cartes, index);
                }
            }
        } catch (ClassCastException e) {
            Component[] composants = panneau.getComponents();
            for (int i = 0; i < composants.length; i++) {
                index = traiterComposant(composants[i], cartes, index);
            }
        }
        return index;
    }
    
    /**
     * Traite un composant : soit l'ajoute comme carte, soit le parcourt récursivement.
     *
     * @param composant le composant à traiter
     * @param cartes le tableau où stocker les cartes trouvées
     * @param index l'index actuel dans le tableau
     * @return le nouvel index après traitement
     */
    private int traiterComposant(Component composant, ReminderCard[] cartes, int index) {
        // Essayer de caster en ReminderCard
        try {
            ReminderCard carte = (ReminderCard) composant;
            cartes[index] = carte;
            return index + 1;
        } catch (ClassCastException e) {
            // si c'est pas une ReminderCard, essayer comme JPanel
            try {
                JPanel sousPanneau = (JPanel) composant;
                return collecterCartesRecursif(sousPanneau, cartes, index);
            } catch (ClassCastException e2) {
                // ni une ReminderCard ni un JPanel, continuer
                return index;
            }
        }
    }
}
