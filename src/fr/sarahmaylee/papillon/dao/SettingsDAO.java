package fr.sarahmaylee.papillon.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.utils.Database;

/**
 * La classe <code>SettingsDAO</code> gère l'accès aux données de configuration
 * dans la base de données. Elle permet de stocker et récupérer des paires clé-valeur.
 * 
 * @version 1.0
 * @author Sarah Maylee
 */
public class SettingsDAO {
    
    /**
     * Récupère la valeur associée à une clé de configuration.
     *
     * @param cle la clé de configuration
     * @return la valeur associée à la clé, ou null si la clé n'existe pas
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public String getValue(String cle) throws SQLException {
        String requete = "SELECT valeur FROM configuration WHERE cle = ?";
        Connection connexion = Database.getConnection();
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setString(1, cle);
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    return resultat.getString("valeur");
                }
            }
        }
        return null;
    }
    
    
    /**
     * Définit la valeur associée à une clé de configuration.
     * Si la clé existe déjà, sa valeur est mise à jour.
     * Si la clé n'existe pas, elle est créée avec la valeur fournie.
     *
     * @param cle la clé de configuration
     * @param valeur la valeur à associer à la clé
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void setValue(String cle, String valeur) throws SQLException {
        String requete = "UPDATE configuration SET valeur = ? WHERE cle = ?";
        Connection connexion = Database.getConnection();
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setString(1, valeur);
            instruction.setString(2, cle);
            int nombreLignes = instruction.executeUpdate();
            
            if (nombreLignes == 0) {
                String requeteInsertion = "INSERT INTO configuration (cle, valeur) VALUES (?, ?)";
                try (PreparedStatement instructionInsertion = connexion.prepareStatement(requeteInsertion)) {
                    instructionInsertion.setString(1, cle);
                    instructionInsertion.setString(2, valeur);
                    instructionInsertion.executeUpdate();
                }
            }
        }
    }
    
    
    /**
     * Récupère toutes les clés et valeurs de configuration.
     * Le tableau retourné contient les clés et valeurs alternées :
     * [clé1, valeur1, clé2, valeur2, ...]
     *
     * @return un tableau contenant toutes les clés et valeurs
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public String[] getAllKeysAndValues() throws SQLException {
        Connection connexion = Database.getConnection();
        String requete = "SELECT COUNT(*) FROM configuration";
        int nombre = 0;
        try (PreparedStatement instructionCompte = connexion.prepareStatement(requete);
             ResultSet resultatCompte = instructionCompte.executeQuery()) {
            if (resultatCompte.next()) {
                nombre = resultatCompte.getInt(1);
            }
        }
        
        String[] resultats = new String[nombre * 2];
        
        String requeteSelect = "SELECT cle, valeur FROM configuration";
        try (PreparedStatement instruction = connexion.prepareStatement(requeteSelect);
             ResultSet resultat = instruction.executeQuery()) {
            
            int index = 0;
            while (resultat.next() && index < resultats.length) {
                resultats[index] = resultat.getString("cle");
                resultats[index + 1] = resultat.getString("valeur");
                index += 2;
            }
        }
        
        return resultats;
    }
}
