package fr.sarahmaylee.papillon.dao;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.utils.Database;

/**
 * La classe <code>ThemeDAO</code> gère l'accès aux données des thèmes dans la base de données.
 * Elle fournit des méthodes pour créer, lire, mettre à jour et supprimer des thèmes.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Theme
 */
public class ThemeDAO {
   
    /**
     * Récupère tous les thèmes de la base de données, triés par identifiant.
     *
     * @return un tableau contenant tous les thèmes
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Theme[] findAll() throws SQLException {
        Connection connexion = Database.getConnection();
        String requeteCompte = "SELECT COUNT(*) FROM theme";
        int nombre = 0;
        try (PreparedStatement instructionCompte = connexion.prepareStatement(requeteCompte);
             ResultSet resultatCompte = instructionCompte.executeQuery()) {
            if (resultatCompte.next()) {
                nombre = resultatCompte.getInt(1);
            }
        }
        
        Theme[] themes = new Theme[nombre];
        
        try (PreparedStatement instruction = connexion.prepareStatement("SELECT * FROM theme ORDER BY id ASC");
             ResultSet resultat = instruction.executeQuery()) {
            
            int index = 0;
            while (resultat.next() && index < nombre) {
                Theme theme = extractThemeFromResultSet(resultat);
                themes[index] = theme;
                index++;
            }
        }
        
        return themes;
    }
    
    /**
     * Récupère un thème par son identifiant.
     *
     * @param identifiant l'identifiant du thème recherché
     * @return le thème trouvé ou null si aucun thème ne correspond
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Theme findById(int identifiant) throws SQLException {
        Theme theme = null;
        
        Connection connexion = Database.getConnection();
        try (PreparedStatement instruction = connexion.prepareStatement("SELECT * FROM theme WHERE id = ?")) {
            instruction.setInt(1, identifiant);
            
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    theme = extractThemeFromResultSet(resultat);
                }
            }
        }
        
        return theme;
    }
    
    /**
     * Insère un nouveau thème dans la base de données.
     *
     * @param theme le thème à insérer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void insert(Theme theme) throws SQLException {
        String requete = "INSERT INTO theme (couleur_r, couleur_g, couleur_b, texte_r, texte_g, texte_b) VALUES (?, ?, ?, ?, ?, ?)";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, theme.getColor().getRed());
            instruction.setInt(2, theme.getColor().getGreen());
            instruction.setInt(3, theme.getColor().getBlue());
            instruction.setInt(4, theme.getTextColor().getRed());
            instruction.setInt(5, theme.getTextColor().getGreen());
            instruction.setInt(6, theme.getTextColor().getBlue());
            
            instruction.executeUpdate();
        }
    }
    
    /**
     * Met à jour un thème existant dans la base de données.
     *
     * @param theme le thème à mettre à jour (doit avoir un identifiant valide)
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void update(Theme theme) throws SQLException {
        String requete = "UPDATE theme SET couleur_r = ?, couleur_g = ?, couleur_b = ?, texte_r = ?, texte_g = ?, texte_b = ? WHERE id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, theme.getColor().getRed());
            instruction.setInt(2, theme.getColor().getGreen());
            instruction.setInt(3, theme.getColor().getBlue());
            instruction.setInt(4, theme.getTextColor().getRed());
            instruction.setInt(5, theme.getTextColor().getGreen());
            instruction.setInt(6, theme.getTextColor().getBlue());
            instruction.setInt(7, theme.getId());
            
            instruction.executeUpdate();
        }
    }
    
    /**
     * Supprime un thème de la base de données par son identifiant.
     *
     * @param identifiant l'identifiant du thème à supprimer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void delete(int identifiant) throws SQLException {
        String requete = "DELETE FROM theme WHERE id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, identifiant);
            instruction.executeUpdate();
        }
    }
    
    
    /**
     * Vérifie si un thème avec les mêmes couleurs existe déjà dans la base de données.
     *
     * @param couleurFond la couleur de fond à rechercher
     * @param couleurTexte la couleur de texte à rechercher
     * @param idExclu l'identifiant d'un thème à exclure de la recherche (-1 pour ne rien exclure)
     * @return true si un thème avec ces couleurs existe, false sinon
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public boolean existsByColors(Color couleurFond, Color couleurTexte, int idExclu) throws SQLException {
        String requete;
        if (idExclu >= 0) {
            requete = "SELECT COUNT(*) FROM theme WHERE couleur_r = ? AND couleur_g = ? AND couleur_b = ? AND texte_r = ? AND texte_g = ? AND texte_b = ? AND id != ?";
        } else {
            requete = "SELECT COUNT(*) FROM theme WHERE couleur_r = ? AND couleur_g = ? AND couleur_b = ? AND texte_r = ? AND texte_g = ? AND texte_b = ?";
        }
        
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, couleurFond.getRed());
            instruction.setInt(2, couleurFond.getGreen());
            instruction.setInt(3, couleurFond.getBlue());
            instruction.setInt(4, couleurTexte.getRed());
            instruction.setInt(5, couleurTexte.getGreen());
            instruction.setInt(6, couleurTexte.getBlue());
            
            if (idExclu >= 0) {
                instruction.setInt(7, idExclu);
            }
            
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    return resultat.getInt(1) > 0;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Extrait un thème avec ResultSet.
     *
     * @param resultat le ResultSet contenant les donnees du thème
     * @return le thème créé
     * @throws SQLException en cas d'erreur de lecture des données
     */
    private Theme extractThemeFromResultSet(ResultSet resultat) throws SQLException {
        int identifiant = resultat.getInt("id");
        int rouge = resultat.getInt("couleur_r");
        int vert = resultat.getInt("couleur_g");
        int bleu = resultat.getInt("couleur_b");
        
        Color couleur = new Color(rouge, vert, bleu);
        
        Color couleurTexte = Color.BLACK;
        
        try {
            int rougeTexte = resultat.getInt("texte_r");
            int vertTexte = resultat.getInt("texte_g");
            int bleuTexte = resultat.getInt("texte_b");
            couleurTexte = new Color(rougeTexte, vertTexte, bleuTexte);
        } catch (SQLException exception) {
        }
        
        return new Theme(identifiant, couleur, couleurTexte);
    }
}