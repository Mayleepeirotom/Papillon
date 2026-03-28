package fr.sarahmaylee.papillon.services;

import java.sql.SQLException;

import fr.sarahmaylee.papillon.config.ApplicationConfig;
import fr.sarahmaylee.papillon.dao.SettingsDAO;

/**
 * La classe <code>SettingsService</code> fournit les services métier pour la gestion
 * des paramètres de l'application. Elle encapsule la logique métier et délègue
 * l'accès aux données au SettingsDAO.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsDAO
 * @see ApplicationConfig
 */
public class SettingsService {
    
    /**
     * DAO pour accéder aux données de configuration.
     */
    private SettingsDAO daoSettings;
    
    /**
     * Constructeur de SettingsService.
     * Initialise le DAO des paramètres.
     */
    public SettingsService() {
        this.daoSettings = new SettingsDAO();
    }
    
    
    /**
     * Récupère le nom de la police utilisée dans l'application.
     *
     * @return le nom de la police, ou la valeur par défaut si non défini
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public String getFontName() throws SQLException {
        String valeur = this.daoSettings.getValue("font.name");
        if (valeur != null) {
            return valeur;
        }
        return ApplicationConfig.NOM_POLICE_DEFAUT;
    }
    
    
    /**
     * Enregistre le nom de la police dans la base de données.
     *
     * @param nomPolice le nom de la police à enregistrer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void saveFontName(String nomPolice) throws SQLException {
        this.daoSettings.setValue("font.name", nomPolice);
    }
    
    
    /**
     * Récupère la taille de la police utilisée dans l'application.
     *
     * @return la taille de la police, ou la valeur par défaut si non défini
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int getFontSize() throws SQLException {
        String valeur = this.daoSettings.getValue("font.size");
        if (valeur != null) {
            try {
                return Integer.parseInt(valeur);
            } catch (NumberFormatException exception) {
                return ApplicationConfig.TAILLE_POLICE_DEFAUT;
            }
        }
        return ApplicationConfig.TAILLE_POLICE_DEFAUT;
    }
    
    
    /**
     * Enregistre la taille de la police dans la base de données.
     *
     * @param taillePolice la taille de la police à enregistrer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void saveFontSize(int taillePolice) throws SQLException {
        this.daoSettings.setValue("font.size", String.valueOf(taillePolice));
    }
    
    
    /**
     * Récupère le mode daltonien activé ou non.
     *
     * @return true si le mode daltonien est activé, false sinon
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public boolean getColorBlindMode() throws SQLException {
        String valeur = this.daoSettings.getValue("colorblind.mode");
        if (valeur != null) {
            return Boolean.parseBoolean(valeur);
        }
        return false;
    }
    
    
    /**
     * Enregistre le mode daltonien dans la base de données.
     *
     * @param modeDaltonien true pour activer le mode daltonien, false sinon
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void saveColorBlindMode(boolean modeDaltonien) throws SQLException {
        this.daoSettings.setValue("colorblind.mode", String.valueOf(modeDaltonien));
    }
    
    
    /**
     * Récupère le mode d'accessibilité utilisé dans l'application.
     *
     * @return le mode d'accessibilité, ou "PAR_DEFAUT" si non défini
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public String getAccessibilityMode() throws SQLException {
        String valeur = this.daoSettings.getValue("accessibility.mode");
        if (valeur != null) {
            return valeur;
        }
        return "PAR_DEFAUT";
    }
    
    
    /**
     * Enregistre le mode d'accessibilité dans la base de données.
     *
     * @param mode le mode d'accessibilité à enregistrer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void saveAccessibilityMode(String mode) throws SQLException {
        this.daoSettings.setValue("accessibility.mode", mode);
    }
    
    
    /**
     * Récupère les identifiants des thèmes filtrés.
     *
     * @return un tableau contenant les identifiants des thèmes filtrés
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int[] getFilteredThemeIds() throws SQLException {
        String valeur = this.daoSettings.getValue("filter.themes");
        if (valeur == null || valeur.isEmpty()) {
            return new int[0];
        }
        
        String[] parties = valeur.split(",");
        int[] themesFiltres = new int[parties.length];
        for (int i = 0; i < parties.length; i++) {
            try {
                themesFiltres[i] = Integer.parseInt(parties[i].trim());
            } catch (NumberFormatException exception) {
                themesFiltres[i] = -1;
            }
        }
        return themesFiltres;
    }
    
    
    /**
     * Enregistre les identifiants des thèmes filtrés dans la base de données.
     *
     * @param ids le tableau contenant les identifiants des thèmes filtrés
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void saveFilteredThemeIds(int[] ids) throws SQLException {
        String chaineFiltres = "";
        for (int i = 0; i < ids.length; i++) {
            if (i > 0) {
                chaineFiltres += ",";
            }
            chaineFiltres += ids[i];
        }
        this.daoSettings.setValue("filter.themes", chaineFiltres);
    }
    
    
    /**
     * Charge tous les paramètres depuis la base de données.
     * Retourne un tableau avec les valeurs dans l'ordre :
     * [nomPolice, taillePolice, modeAccessibilite, modeDaltonien, themesFiltres]
     *
     * @return un tableau contenant tous les paramètres
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public String[] loadAllSettings() throws SQLException {
        String[] toutesLesValeurs = this.daoSettings.getAllKeysAndValues();
        String[] resultats = new String[5];
        resultats[0] = ApplicationConfig.NOM_POLICE_DEFAUT;
        resultats[1] = String.valueOf(ApplicationConfig.TAILLE_POLICE_DEFAUT);
        resultats[2] = "PAR_DEFAUT";
        resultats[3] = "false";
        resultats[4] = "";
        
        for (int i = 0; i < toutesLesValeurs.length; i += 2) {
            String cle = toutesLesValeurs[i];
            String valeur = toutesLesValeurs[i + 1];
            
            if (cle != null && valeur != null) {
                switch (cle) {
                    case "font.name":
                        resultats[0] = valeur;
                        break;
                    case "font.size":
                        resultats[1] = valeur;
                        break;
                    case "colorblind.mode":
                        resultats[3] = valeur;
                        break;
                    case "accessibility.mode":
                        resultats[2] = valeur;
                        break;
                    case "filter.themes":
                        resultats[4] = valeur;
                        break;
                }
            }
        }
        
        return resultats;
    }
}
