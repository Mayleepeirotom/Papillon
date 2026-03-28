package fr.sarahmaylee.papillon.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.entities.Reminder;
import fr.sarahmaylee.papillon.entities.Theme;
import fr.sarahmaylee.papillon.utils.Database;

/**
 * La classe <code>ReminderDAO</code> gère l'accès aux données des rappels dans la base de données.
 * Elle fournit des méthodes pour créer, lire, mettre à jour et supprimer des rappels.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Reminder
 * @see ThemeDAO
 */
public class ReminderDAO {
    
    /**
     * DAO pour acceder aux thèmes.
     */
    private ThemeDAO daoTheme;
    
    /**
     * Constructeur de ReminderDAO.
     * Initialise le DAO des thèmes.
     */
    public ReminderDAO() {
        this.daoTheme = new ThemeDAO();
    }
    
    
    /**
     * Charge tous les thèmes depuis la base de données.
     *
     * @return un tableau contenant tous les thèmes
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    private Theme[] chargerTousLesThemes() throws SQLException {
        return this.daoTheme.findAll();
    }
    
    
    /**
     * Trouve un thème dans un tableau par son identifiant.
     *
     * @param themes le tableau de thèmes à parcourir
     * @param identifiant l'identifiant du thème recherché
     * @return le thème trouvé ou null si aucun thème ne correspond
     */
    private Theme trouverThemeParId(Theme[] themes, int identifiant) {
        for (int i = 0; i < themes.length; i++) {
            if (themes[i].getId() == identifiant) {
                return themes[i];
            }
        }
        return null;
    }
    
    
    /**
     * Récupère tous les rappels de la base de données, triés par rang.
     *
     * @return un tableau contenant tous les rappels
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Reminder[] findAll() throws SQLException {
        Theme[] tousLesThemes = chargerTousLesThemes();
        
        Connection connexion = Database.getConnection();
        String requeteCompte = "SELECT COUNT(*) FROM rappel";
        int nombre = 0;
        try (PreparedStatement instructionCompte = connexion.prepareStatement(requeteCompte);
             ResultSet resultatCompte = instructionCompte.executeQuery()) {
            if (resultatCompte.next()) {
                nombre = resultatCompte.getInt(1);
            }
        }
        
        Reminder[] rappels = new Reminder[nombre];
        
        try (PreparedStatement instruction = connexion.prepareStatement("SELECT * FROM rappel ORDER BY rang ASC");
             ResultSet resultat = instruction.executeQuery()) {
            
            int index = 0;
            while (resultat.next() && index < nombre) {
                Reminder rappel = extractReminderFromResultSet(resultat, tousLesThemes);
                rappels[index] = rappel;
                index++;
            }
        }
        
        return rappels;
    }
    
    
    /**
     * Récupère un rappel par son identifiant.
     *
     * @param identifiant l'identifiant du rappel recherché
     * @return le rappel trouvé ou null si aucun rappel ne correspond
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Reminder findById(int identifiant) throws SQLException {
        Theme[] tousLesThemes = chargerTousLesThemes();
        Reminder rappel = null;
        
        Connection connexion = Database.getConnection();
        try (PreparedStatement instruction = connexion.prepareStatement("SELECT * FROM rappel WHERE id = ?")) {
            instruction.setInt(1, identifiant);
            
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    rappel = extractReminderFromResultSet(resultat, tousLesThemes);
                }
            }
        }
        
        return rappel;
    }
    
    
    /**
     * Insère un nouveau rappel dans la base de données.
     *
     * @param rappel le rappel à insérer
     * @return l'identifiant généré pour le rappel inséré
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int insert(Reminder rappel) throws SQLException {
        String requete = "INSERT INTO rappel (titre, contenu, theme_id, rang) VALUES (?, ?, ?, ?)";
        int identifiant = -1;
        Connection connexion = Database.getConnection();
        
        Integer themeId = null;
        if (rappel.getTheme() != null) {
            themeId = rappel.getTheme().getId();
        }
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete, PreparedStatement.RETURN_GENERATED_KEYS)) {
            instruction.setString(1, rappel.getTitle());
            instruction.setString(2, rappel.getContent());
            
            if (themeId != null) {
                instruction.setInt(3, themeId);
            } else {
                instruction.setNull(3, java.sql.Types.INTEGER);
            }
            instruction.setInt(4, rappel.getRank());
            
            instruction.executeUpdate();
            
            try (ResultSet clesGenerees = instruction.getGeneratedKeys()) {
                if (clesGenerees.next()) {
                    identifiant = clesGenerees.getInt(1);
                }
            }
        }
        
        return identifiant;
    }
    
    
    /**
     * Met à jour un rappel existant dans la base de données.
     *
     * @param rappel le rappel à mettre à jour (doit avoir un identifiant valide)
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void update(Reminder rappel) throws SQLException {
        String requete = "UPDATE rappel SET titre = ?, contenu = ?, theme_id = ?, rang = ? WHERE id = ?";
        Connection connexion = Database.getConnection();
        
        Integer themeId = null;
        if (rappel.getTheme() != null) {
            themeId = rappel.getTheme().getId();
        }
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setString(1, rappel.getTitle());
            instruction.setString(2, rappel.getContent());
            
            if (themeId != null) {
                instruction.setInt(3, themeId);
            } else {
                instruction.setNull(3, java.sql.Types.INTEGER);
            }
            instruction.setInt(4, rappel.getRank());
            instruction.setInt(5, rappel.getId());
            
            instruction.executeUpdate();
        }
    }
    
    /**
     * Échange les rangs de deux rappels directement en base de données.
     * Les rangs sont fournis directement pour éviter les requetes inutiles.
     *
     * @param idRappel1 l'identifiant du premier rappel
     * @param rang1 le rang du premier rappel
     * @param idRappel2 l'identifiant du deuxième rappel
     * @param rang2 le rang du deuxième rappel
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void echangerRangs(int idRappel1, int rang1, int idRappel2, int rang2) throws SQLException {
        Connection connexion = Database.getConnection();
        connexion.setAutoCommit(false);
        
        try {
            // Échanger les rangs avec deux UPDATE dans une transaction
            try (PreparedStatement instruction1 = connexion.prepareStatement("UPDATE rappel SET rang = ? WHERE id = ?")) {
                instruction1.setInt(1, rang2);
                instruction1.setInt(2, idRappel1);
                instruction1.executeUpdate();
            }
            
            try (PreparedStatement instruction2 = connexion.prepareStatement("UPDATE rappel SET rang = ? WHERE id = ?")) {
                instruction2.setInt(1, rang1);
                instruction2.setInt(2, idRappel2);
                instruction2.executeUpdate();
            }
            
            connexion.commit();
        } catch (SQLException exception) {
            connexion.rollback();
            throw exception;
        } finally {
            connexion.setAutoCommit(true);
        }
    }
    
    /**
     * Trouve l'identifiant du rappel avec un rang adjacent.
     *
     * @param rangVoisin le rang du voisin recherché
     * @return l'identifiant du rappel voisin ou -1 si aucun
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int trouverIdParRang(int rangVoisin) throws SQLException {
        Connection connexion = Database.getConnection();
        try (PreparedStatement instruction = connexion.prepareStatement("SELECT id FROM rappel WHERE rang = ?")) {
            instruction.setInt(1, rangVoisin);
            
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    return resultat.getInt(1);
                }
            }
        }
        
        return -1;
    }
    
    
    /**
     * Supprime un rappel de la base de données par son identifiant.
     *
     * @param identifiant l'identifiant du rappel à supprimer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void delete(int identifiant) throws SQLException {
        String requete = "DELETE FROM rappel WHERE id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, identifiant);
            instruction.executeUpdate();
        }
    }
    
    
    /**
     * Met à jour les rangs de plusieurs rappels dans une transaction.
     *
     * @param rappels le tableau de rappels avec leurs nouveaux rangs
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void updateRanks(Reminder[] rappels) throws SQLException {
        String requete = "UPDATE rappel SET rang = ? WHERE id = ?";
        Connection connexion = Database.getConnection();
        connexion.setAutoCommit(false);
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            for (int i = 0; i < rappels.length; i++) {
                instruction.setInt(1, rappels[i].getRank());
                instruction.setInt(2, rappels[i].getId());
                instruction.addBatch();
            }
            
            instruction.executeBatch();
            connexion.commit();
        } catch (SQLException exception) {
            connexion.rollback();
            throw exception;
        } finally {
            connexion.setAutoCommit(true);
        }
    }
    
    
    /**
     * Supprime tous les rappels associés à un thème donné.
     *
     * @param identifiantTheme l'identifiant du thème
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void deleteByTheme(int identifiantTheme) throws SQLException {
        String requete = "DELETE FROM rappel WHERE theme_id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, identifiantTheme);
            instruction.executeUpdate();
        }
    }
    
    
    /**
     * Retire le thème de tous les rappels qui l'utilisent (met theme_id à NULL).
     *
     * @param identifiantTheme l'identifiant du thème à retirer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void removeThemeFromReminders(int identifiantTheme) throws SQLException {
        String requete = "UPDATE rappel SET theme_id = NULL WHERE theme_id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, identifiantTheme);
            instruction.executeUpdate();
        }
    }
    
    
    /**
     * Compte le nombre de rappels associés à un thème donné.
     *
     * @param identifiantTheme l'identifiant du thème
     * @return le nombre de rappels associés au thème
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int countByTheme(int identifiantTheme) throws SQLException {
        String requete = "SELECT COUNT(*) FROM rappel WHERE theme_id = ?";
        Connection connexion = Database.getConnection();
        
        try (PreparedStatement instruction = connexion.prepareStatement(requete)) {
            instruction.setInt(1, identifiantTheme);
            
            try (ResultSet resultat = instruction.executeQuery()) {
                if (resultat.next()) {
                    return resultat.getInt(1);
                }
            }
        }
        
        return 0;
    }
    
    
    /**
     * Extrait un rappel depuis un ResultSet et associe son thème.
     *
     * @param resultat le ResultSet contenant les données du rappel
     * @param tousLesThemes le tableau de tous les thèmes disponibles
     * @return le rappel créé avec son thème associé
     * @throws SQLException en cas d'erreur de lecture des données
     */
    private Reminder extractReminderFromResultSet(ResultSet resultat, Theme[] tousLesThemes) throws SQLException {
        int identifiant = resultat.getInt("id");
        String titre = resultat.getString("titre");
        String contenu = resultat.getString("contenu");
        int identifiantTheme = resultat.getInt("theme_id");
        int rang = resultat.getInt("rang");
        
        Theme theme = null;
        if (!resultat.wasNull()) {
            theme = trouverThemeParId(tousLesThemes, identifiantTheme);
        }
        
        return new Reminder(identifiant, titre, contenu, theme, rang);
    }
}
