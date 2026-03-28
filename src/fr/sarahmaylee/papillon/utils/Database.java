package fr.sarahmaylee.papillon.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * La classe <code>Database</code> gère la connexion à la base de données MariaDB.
 * Elle utilise le pattern singleton pour maintenir une seule connexion partagée.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class Database {
    
    /**
     * URL de connexion à la base de données MariaDB.
     */
    private static final String URL_BASE_DE_DONNEES = "jdbc:mariadb://dwarves.iut-fbleau.fr/peirotom";
    
    /**
     * Nom d'utilisateur pour la connexion à la base de données.
     */
    private static final String UTILISATEUR_BASE_DE_DONNEES = "peirotom";
    
    /**
     * Mot de passe pour la connexion à la base de données.
     */
    private static final String MOT_DE_PASSE_BASE_DE_DONNEES = "PHPmdpp";
    
    /**
     * Connexion partagée à la base de données.
     */
    private static Connection connexion;
    
    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private Database() {
    }
    
    /**
     * Récupère la connexion à la base de données.
     * Crée une nouvelle connexion si elle n'existe pas ou si elle est fermée.
     *
     * @return la connexion à la base de données
     * @throws SQLException en cas d'erreur de connexion ou si le driver n'est pas trouvé
     */
    public static Connection getConnection() throws SQLException {
        if (connexion == null || connexion.isClosed()) {
            try {
                Class.forName("org.mariadb.jdbc.Driver");
                connexion = DriverManager.getConnection(
                        URL_BASE_DE_DONNEES,
                        UTILISATEUR_BASE_DE_DONNEES,
                        MOT_DE_PASSE_BASE_DE_DONNEES
                );
            } catch (ClassNotFoundException exception) {
                throw new SQLException("Driver MariaDB non trouvé", exception);
            }
        }
        return connexion;
    }
}
