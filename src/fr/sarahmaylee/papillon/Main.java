package fr.sarahmaylee.papillon;

import java.sql.SQLException;

import fr.sarahmaylee.papillon.ui.windows.MainWindow;
import fr.sarahmaylee.papillon.utils.Database;

/**
 * La classe <code>Main</code> contient la méthode principale de l'application Papillon.
 * Elle initialise la connexion à la base de données et lance l'interface utilisateur.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see MainWindow
 * @see Database
 */
public class Main {
    
    /**
     * Point d'entrée principal de l'application.
     * Initialise la connexion à la BD et affiche la fenêtre principale.
     *
     * @param arguments les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] arguments) {
        try {
            Database.getConnection();
        } catch (SQLException exception) {
            exception.printStackTrace();
            System.err.println("Erreur de connexion à la base de données : " + exception.getMessage());
            System.exit(1);
        }

        MainWindow fenetre = new MainWindow();
    }
}
