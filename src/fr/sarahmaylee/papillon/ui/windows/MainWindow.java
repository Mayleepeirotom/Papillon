package fr.sarahmaylee.papillon.ui.windows;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import fr.sarahmaylee.papillon.services.ReminderService;
import fr.sarahmaylee.papillon.ui.components.PanelBoutons;
import fr.sarahmaylee.papillon.ui.components.PanelFondPersonnalise;
import fr.sarahmaylee.papillon.ui.dialogs.AddReminderDialog;
import fr.sarahmaylee.papillon.ui.dialogs.SettingsDialog;
import fr.sarahmaylee.papillon.ui.listeners.MainWindowListener;
import fr.sarahmaylee.papillon.ui.panels.ReminderListPanel;
import fr.sarahmaylee.papillon.config.ApplicationConfig;
import fr.sarahmaylee.papillon.utils.UIUtils;

/**
 * Fenêtre principale de l'application 
 * 
 * Cette classe représente la fenêtre principale de l'application qui affiche
 * la liste des rappels et permet d'interagir avec eux. La fenêtre est positionnée
 * en bas à gauche de l'écran et reste toujours au premier plan.
 * 
 * La fenêtre contient :
 * 
 *   Un panneau affichant la liste des rappels
 *   Un bouton pour ajouter un nouveau rappel
 *   Un bouton pour accéder aux paramètres
 * 
 * @author Sarah Maylee
 * @version 1.0
 */
public class MainWindow extends JFrame {
    
    /** Service de gestion des rappels pour les opérations de base de données */
    private ReminderService serviceRappel;
    
    /** Panneau affichant la liste des rappels */
    private ReminderListPanel panelListeRappels;
    
    /** Bouton permettant d'ajouter un nouveau rappel */
    private JButton boutonAjouter;
    
    /** Bouton permettant d'accéder aux paramètres de l'application */
    private JButton SettingsDarketres;
    
    
    /**
     * Constructeur de la fenêtre principale.
     * 
     * Initialise tous les composants de la fenêtre, configure la mise en page,
     * définit les propriétés de la fenêtre et charge les rappels depuis la BD.
     * La fenêtre est rendue visible avant le chargement des rappels
     * pour améliorer la réactivité de l'interface utilisateur.
     */
    public MainWindow() {
        super(ApplicationConfig.TITRE_APPLICATION);
        this.serviceRappel = new ReminderService();
        
        initComponents();
        layoutComponents();
        setupWindow();
        this.setVisible(true);
        chargerRappels();
    }
    
    
    /**
     * Initialise tous les composants de la fenêtre.
     * 
     * Crée et configure le panneau de liste des rappels ainsi que les boutons
     * d'action (ajouter et paramètres) avec leurs écouteurs d'événements respectifs.
     */
    private void initComponents() {
        this.panelListeRappels = new ReminderListPanel(this, this.serviceRappel);
        
        this.boutonAjouter = UIUtils.creerBoutonImage("ressources/img/AddClear.png");
        this.boutonAjouter.addActionListener(new MainWindowListener(this, MainWindowListener.ACTION_ADD));
        
        this.SettingsDarketres = UIUtils.creerBoutonImage("ressources/img/SettingsClear.png");
        this.SettingsDarketres.addActionListener(new MainWindowListener(this, MainWindowListener.ACTION_SETTINGS));
    }
    
    
    /**
     * Organise la mise en page de tous les composants dans la fenêtre.
     * 
     * Configure la disposition des élements avec un BorderLayout :
     *   Le panneau de liste des rappels au centre
     *   Un padding en haut pour l'espacement
     *   Les boutons d'action en bas
     */
    private void layoutComponents() {
        JPanel panelPrincipal = new PanelFondPersonnalise();
        panelPrincipal.setLayout(new BorderLayout());
        
        JPanel panelContenu = new JPanel();
        panelContenu.setLayout(new BorderLayout());
        panelContenu.setOpaque(false);
        
        JPanel paddingNord = new JPanel();
        paddingNord.setPreferredSize(new Dimension(0, 6));
        paddingNord.setOpaque(false);
        
        panelContenu.add(paddingNord, BorderLayout.NORTH);
        panelContenu.add(this.panelListeRappels, BorderLayout.CENTER);
        
        JPanel panelBoutons = new PanelBoutons();
        panelBoutons.setLayout(new BorderLayout());
        
        JPanel panelBoutonsInterne = new JPanel();
        panelBoutonsInterne.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 8));
        panelBoutonsInterne.setOpaque(false);
        panelBoutonsInterne.add(this.boutonAjouter);
        panelBoutonsInterne.add(this.SettingsDarketres);
        
        panelBoutons.add(panelBoutonsInterne, BorderLayout.CENTER);
        
        int hauteurBouton = this.boutonAjouter.getPreferredSize().height;
        Dimension taillePanelBoutons = new Dimension(0, hauteurBouton + 16);

        panelBoutons.setPreferredSize(taillePanelBoutons);
        panelBoutons.setMaximumSize(new Dimension(Integer.MAX_VALUE, taillePanelBoutons.height));
        
        panelPrincipal.add(panelContenu, BorderLayout.CENTER);
        panelPrincipal.add(panelBoutons, BorderLayout.SOUTH);
        
        this.setContentPane(panelPrincipal);
    }
    
    
    /**
     * Configure les proprietés de la fenêtre.
     * Définit :
     *   L'opération de fermeture par défaut (EXIT_ON_CLOSE)
     *   La couleur de fond
     *   La taille initiale (280x380 pixels)
     *   La taille minimale (250x180 pixels)
     *   La position en bas à gauche de l'écran
     *   Le mode "toujours au premier plan"
     */
    private void setupWindow() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(248, 249, 250));
        
        int largeur = 280;
        int hauteur = 380;
        this.setSize(largeur, hauteur);
        
        this.setMinimumSize(new Dimension(250, 180));
        
        Dimension tailleEcran = Toolkit.getDefaultToolkit().getScreenSize();
        int decalageX = 60;
        int decalageY = 10;
        int positionX = decalageX;
        int positionY = tailleEcran.height - hauteur - decalageY;
        
        this.setLocation(positionX, positionY);
        
        this.setAlwaysOnTop(true);
    }
    
    
    /**
     * Charge les rappels depuis la base de données et les affiche dans le panneau.
     * 
     * En cas d'erreur lors du chargement, un message d'erreur est affiché
     * à l'utilisateur via une boîte de dialogue.
     * 
     * @throws SQLException si une erreur survient lors de l'accès à la base de données
     */
    private void chargerRappels() {
        try {
            this.panelListeRappels.loadReminders();
        } catch (SQLException exception) {
            afficherErreur("Erreur lors du chargement des rappels", exception);
        }
    }
    
    
    /**
     * Rafraîchit l'affichage de la liste des rappels.
     * 
     * Recharge les rappels depuis la base de données et met à jour l'affichage.
     * Cette méthode est appelée après des opérations qui modifient les rappels
     * (ajout, modification, suppression) pour synchroniser l'interface avec les données.
     */
    public void refreshReminders() {
        chargerRappels();
    }
    
    /**
     * Échange visuellement deux cartes sans recharger depuis la base de données.
     * Cette méthode nous sert à réduire la latence.
     *
     * @param idRappel1 l'identifiant du premier rappel
     * @param idRappel2 l'identifiant du deuxième rappel
     */
    public void echangerCartes(int idRappel1, int idRappel2) {
        this.panelListeRappels.echangerCartes(idRappel1, idRappel2);
    }
    
    /**
     * Récupère le panneau de liste des rappels.
     *
     * @return le panneau de liste des rappels
     */
    public ReminderListPanel getReminderListPanel() {
        return this.panelListeRappels;
    }
    
    
    /**
     * Affiche le dialogue d'ajout d'un nouveau rappel.
     * Ouvre une boîte de dialogue modale permettant à l'utilisateur de créer
     * un nouveau rappel. Si l'utilisateur confirme l'ajout, la liste des rappels
     * est automatiquement rafraîchie pour afficher le nouveau rappel.
     * 
     * En cas d'erreur lors de l'ouverture du dialogue, un message d'erreur
     * est affiché à l'utilisateur.
     */
    public void showAddDialog() {
        try {
            AddReminderDialog dialogue = new AddReminderDialog(this, this.serviceRappel);
            dialogue.setVisible(true);
            
            if (dialogue.isConfirmed()) {
                refreshReminders();
            }
        } catch (SQLException exception) {
            afficherErreur("Erreur lors de l'ouverture du dialogue d'ajout", exception);
        }
    }
    
    
    /**
     * Affiche le dialogue des paramètres de l'application.
     * Ouvre une boîte de dialogue modale permettant à l'utilisateur de modifier
     * les paramètres de l'application. Si l'utilisateur confirme les modifications,
     * la liste des rappels est automatiquement rafraîchie pour appliquer les changements.
     */
    public void showSettingsDialog() {
        SettingsDialog dialogue = new SettingsDialog(this, this.serviceRappel);
        dialogue.setVisible(true);
        
        if (dialogue.isConfirmed()) {
            refreshReminders();
        }
    }
    
    
    /**
     * Affiche un message d'erreur à l'utilisateur.
     * Utilise la classe UIUtils pour afficher une boîte de dialogue d'erreur.
     * Si une exception est fournie, ses détails sont également affichés.
     * 
     * @param message le message d'erreur à afficher
     * @param exception l'exception associée à l'erreur
     */
    private void afficherErreur(String message, Exception exception) {
        if (exception != null) {
            UIUtils.afficherErreur(this, message, exception);
        } else {
            UIUtils.afficherErreur(this, message);
        }
    }

    
}
