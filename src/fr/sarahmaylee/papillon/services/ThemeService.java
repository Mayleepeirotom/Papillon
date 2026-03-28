package fr.sarahmaylee.papillon.services;

import java.sql.SQLException;

import fr.sarahmaylee.papillon.dao.ThemeDAO;
import fr.sarahmaylee.papillon.entities.Theme;

/**
 * La classe <code>ThemeService</code> fournit les services métier pour la gestion des thèmes.
 * Elle encapsule la logique métier et délègue l'accès aux données au ThemeDAO.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Theme
 * @see ThemeDAO
 */
public class ThemeService {
    
    /**
     * DAO pour accéder aux données des thèmes.
     */
    private ThemeDAO daoTheme;
    
    /**
     * Constructeur de ThemeService.
     * Initialise le DAO des thèmes.
     */
    public ThemeService() {
        this.daoTheme = new ThemeDAO();
    }
    
    /**
     * Récupère tous les thèmes de la base de données.
     *
     * @return un tableau contenant tous les thèmes
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Theme[] getAllThemes() throws SQLException {
        return this.daoTheme.findAll();
    }
    
    /**
     * Récupère un thème par son identifiant.
     *
     * @param identifiant l'identifiant du thème recherché
     * @return le thème trouvé ou null si aucun thème ne correspond
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Theme getThemeById(int identifiant) throws SQLException {
        return this.daoTheme.findById(identifiant);
    }
    
    /**
     * Crée un nouveau thème dans la base de données.
     * Vérifie que le thème n'existe pas déjà avant de le créer.
     *
     * @param theme le thème à créer
     * @throws IllegalArgumentException si un thème avec les mêmes couleurs existe déjà
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void createTheme(Theme theme) throws SQLException {
        if (this.daoTheme.existsByColors(theme.getColor(), theme.getTextColor(), -1)) {
            throw new IllegalArgumentException("Ce thème existe déjà");
        }
        this.daoTheme.insert(theme);
    }
    
    /**
     * Met à jour un thème existant dans la base de données.
     * Vérifie que le thème modifié n'existe pas déjà avec les nouvelles couleurs.
     *
     * @param theme le thème à mettre à jour
     * @throws IllegalArgumentException si un autre thème avec les mêmes couleurs existe déjà
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void updateTheme(Theme theme) throws SQLException {
        if (this.daoTheme.existsByColors(theme.getColor(), theme.getTextColor(), theme.getId())) {
            throw new IllegalArgumentException("Ce thème existe déjà");
        }
        this.daoTheme.update(theme);
    }
    
    /**
     * Supprime un thème de la base de données.
     *
     * @param identifiant l'identifiant du thème à supprimer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void deleteTheme(int identifiant) throws SQLException {
        this.daoTheme.delete(identifiant);
    }
}
