package fr.sarahmaylee.papillon.utils;

import java.awt.Font;
import java.sql.SQLException;

import fr.sarahmaylee.papillon.config.ApplicationConfig;
import fr.sarahmaylee.papillon.services.SettingsService;

/**
 * La classe <code>Settings</code> gère les paramètres de l'application en utilisant
 * le pattern singleton. Elle charge et sauvegarde les paramètres depuis la base de données.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see SettingsService
 * @see ApplicationConfig
 */
public class Settings {
    
    /**
     * Instance unique de Settings (pattern singleton).
     */
    private static Settings instance;
    
    /**
     * Service pour accéder aux paramètres dans la base de données.
     */
    private SettingsService serviceSettings;
    
    /**
     * Police de caractères utilisée dans l'application.
     */
    private Font police;
    
    /**
     * Indique si le mode daltonien est activé.
     */
    private boolean modeDaltonien;
    
    /**
     * Mode d'accessibilité actuel de l'application.
     */
    private String modeAccessibilite;
    
    /**
     * Tableau contenant les identifiants des thèmes filtrés.
     */
    private int[] themesFiltres;
    
    /**
     * Constante pour le mode d'accessibilité normal (par défaut).
     */
    public static final String MODE_ACCESSIBILITE_NORMAL = "PAR_DEFAUT";
    
    /**
     * Constante pour le mode d'accessibilité protanopie (rouge faible).
     */
    public static final String MODE_ACCESSIBILITE_PROTANOPIE = "PROTANOPIA";
    
    /**
     * Constante pour le mode d'accessibilité deutéranopie (vert faible).
     */
    public static final String MODE_ACCESSIBILITE_DEUTERANOPIE = "DEUTERANOPIA";
    
    /**
     * Constante pour le mode d'accessibilité tritanopie (bleu faible).
     */
    public static final String MODE_ACCESSIBILITE_TRITANOPIE = "TRITANOPIA";

    /**
     * Constructeur privé pour implémenter le pattern singleton.
     * Charge les paramètres depuis la base de données.
     */
    private Settings() {
        this.serviceSettings = new SettingsService();
        loadSettings();
    }
    
    /**
     * Renvoie l'instance unique de Settings (pattern singleton).
     *
     * @return l'instance unique de Settings
     */
    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }
    
    
    /**
     * Charge les paramètres depuis la base de données.
     * Utilise les valeurs par défaut en cas d'erreur.
     */
    private void loadSettings() {
        try {
            String[] resultats = this.serviceSettings.loadAllSettings();
            String nomPolice = resultats[0];
            int taillePolice = Integer.parseInt(resultats[1]);
            String chaineModeAccessibilite = resultats[2];
            String chaineModeDaltonien = resultats[3];
            String chaineThemesFiltres = resultats[4];
            
            this.police = new Font(nomPolice, Font.PLAIN, taillePolice);
            this.modeDaltonien = Boolean.parseBoolean(chaineModeDaltonien);
            
            if (MODE_ACCESSIBILITE_NORMAL.equals(chaineModeAccessibilite)
                    || MODE_ACCESSIBILITE_PROTANOPIE.equals(chaineModeAccessibilite)
                    || MODE_ACCESSIBILITE_DEUTERANOPIE.equals(chaineModeAccessibilite)
                    || MODE_ACCESSIBILITE_TRITANOPIE.equals(chaineModeAccessibilite)) {
                this.modeAccessibilite = chaineModeAccessibilite;
            } else {
                this.modeAccessibilite = MODE_ACCESSIBILITE_NORMAL;
            }
            
            if (chaineThemesFiltres == null || chaineThemesFiltres.isEmpty()) {
                this.themesFiltres = new int[0];
            } else {
                String[] parties = chaineThemesFiltres.split(",");
                this.themesFiltres = new int[parties.length];
                for (int i = 0; i < parties.length; i++) {
                    try {
                        this.themesFiltres[i] = Integer.parseInt(parties[i].trim());
                    } catch (NumberFormatException exception) {
                        this.themesFiltres[i] = -1;
                    }
                }
            }
        } catch (SQLException exception) {
            System.err.println("Erreur lors du chargement de la configuration : " + exception.getMessage());
            this.police = new Font(ApplicationConfig.NOM_POLICE_DEFAUT, Font.PLAIN, ApplicationConfig.TAILLE_POLICE_DEFAUT);
            this.modeDaltonien = false;
            this.modeAccessibilite = MODE_ACCESSIBILITE_NORMAL;
            this.themesFiltres = new int[0];
        }
    }
    
    
    /**
     * Sauvegarde les paramètres actuels dans la base de données.
     */
    public void saveSettings() {
        try {
            this.serviceSettings.saveFontSize(this.police.getSize());
            this.serviceSettings.saveColorBlindMode(this.modeDaltonien);
            this.serviceSettings.saveAccessibilityMode(this.modeAccessibilite);
            this.serviceSettings.saveFilteredThemeIds(this.themesFiltres);
        } catch (SQLException exception) {
            System.err.println("Erreur lors de la sauvegarde de la configuration : " + exception.getMessage());
        }
    }
    
    public String getFontName() {
        try {
            return this.serviceSettings.getFontName();
        } catch (SQLException exception) {
            System.err.println("Erreur lors de la récupération du nom de police : " + exception.getMessage());
            return ApplicationConfig.NOM_POLICE_DEFAUT;
        }
    }
    
    public void saveFontName(String nomPoliceExact) {
        try {
            this.serviceSettings.saveFontName(nomPoliceExact);
        } catch (SQLException exception) {
            System.err.println("Erreur lors de la sauvegarde du nom de police : " + exception.getMessage());
        }
    }
    
    
    public Font getFont() {
        return this.police;
    }
    
    
    public void setFont(Font police) {
        this.police = police;
    }
    
    
    public boolean isColorBlindMode() {
        return this.modeDaltonien;
    }
    
    
    public void setColorBlindMode(boolean modeDaltonien) {
        this.modeDaltonien = modeDaltonien;
    }
    
    public static String getAccessibilityModeLabel(String mode) {
        if (MODE_ACCESSIBILITE_PROTANOPIE.equals(mode)) {
            return "Protanopie (Rouge faible)";
        } else if (MODE_ACCESSIBILITE_DEUTERANOPIE.equals(mode)) {
            return "Deutéranopie (Vert faible)";
        } else if (MODE_ACCESSIBILITE_TRITANOPIE.equals(mode)) {
            return "Tritanopie (Bleu faible)";
        } else {
            return "Par défaut";
        }
    }
    
    
    /**
     * Renvoie le code d'un mode d'accessibilité à partir de son libellé.
     *
     * @param libelle le libellé du mode d'accessibilité
     * @return le code correspondant au libellé
     */
    public static String getAccessibilityModeFromLabel(String libelle) {
        if ("Protanopie (Rouge faible)".equals(libelle)) {
            return MODE_ACCESSIBILITE_PROTANOPIE;
        } else if ("Deutéranopie (Vert faible)".equals(libelle)) {
            return MODE_ACCESSIBILITE_DEUTERANOPIE;
        } else if ("Tritanopie (Bleu faible)".equals(libelle)) {
            return MODE_ACCESSIBILITE_TRITANOPIE;
        } else {
            return MODE_ACCESSIBILITE_NORMAL;
        }
    }
    
    
    /**
     * Renvoie le mode d'accessibilité actuel.
     *
     * @return le mode d'accessibilité actuel
     */
    public String getAccessibilityMode() {
        return this.modeAccessibilite;
    }
    
    
    /**
     * Modifie le mode d'accessibilité.
     *
     * @param mode le nouveau mode d'accessibilité
     */
    public void setAccessibilityMode(String mode) {
        this.modeAccessibilite = mode;
    }
    
    
    /**
     * Renvoie les identifiants des thèmes filtrés.
     *
     * @return un tableau contenant les identifiants des thèmes filtrés
     */
    public int[] getFilteredThemeIds() {
        return this.themesFiltres;
    }
    
    
    /**
     * Modifie les identifiants des thèmes filtrés.
     *
     * @param ids le nouveau tableau d'identifiants de thèmes filtrés
     */
    public void setFilteredThemeIds(int[] ids) {
        this.themesFiltres = ids;
    }
}
