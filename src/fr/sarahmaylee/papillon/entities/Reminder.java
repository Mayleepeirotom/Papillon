package fr.sarahmaylee.papillon.entities;

/**
 * La classe <code>Reminder</code> représente un rappel dans l'application.
 * Un rappel contient un titre, un contenu, un thème et un rang pour l'ordonnancement.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Theme
 */
public class Reminder {
    
    /**
     * Identifiant unique du rappel dans la base de données.
     */
    private int identifiant;
    
    /**
     * Titre du rappel (50 caractères maximum).
     */
    private String titre;
    
    /**
     * Contenu du rappel (4 lignes maximum, 50 caractères par ligne).
     */
    private String contenu;
    
    /**
     * Thème associé au rappel.
     */
    private Theme theme;
    
    /**
     * Rang du rappel pour l'ordonnancement dans la liste.
     */
    private int rang;
    
    /**
     * Constructeur complet d'un rappel.
     *
     * @param identifiant l'identifiant unique du rappel
     * @param titre le titre du rappel
     * @param contenu le contenu du rappel
     * @param theme le thème associé au rappel
     * @param rang le rang du rappel pour l'ordonnancement
     */
    public Reminder(int identifiant, String titre, String contenu, Theme theme, int rang) {
        this.identifiant = identifiant;
        this.titre = titre;
        this.contenu = contenu;
        this.theme = theme;
        this.rang = rang;
    }
    
    /**
     * Constructeur d'un nouveau rappel sans identifiant (pour création).
     *
     * @param titre le titre du rappel
     * @param contenu le contenu du rappel
     * @param theme le thème associé au rappel
     * @param rang le rang du rappel pour l'ordonnancement
     */
    public Reminder(String titre, String contenu, Theme theme, int rang) {
        this(-1, titre, contenu, theme, rang);
    }
    
    /**
     * Renvoie l'identifiant unique du rappel.
     *
     * @return l'identifiant unique du rappel
     */
    public int getId() {
        return this.identifiant;
    }
    
    /**
     * Modifie l'identifiant unique du rappel.
     *
     * @param identifiant le nouvel identifiant unique du rappel
     */
    public void setId(int identifiant) {
        this.identifiant = identifiant;
    }
    
    /**
     * Renvoie le titre du rappel.
     *
     * @return le titre du rappel
     */
    public String getTitle() {
        return this.titre;
    }
    
    /**
     * Modifie le titre du rappel.
     *
     * @param titre le nouveau titre du rappel
     */
    public void setTitle(String titre) {
        this.titre = titre;
    }
    
    /**
     * Renvoie le contenu du rappel.
     *
     * @return le contenu du rappel
     */
    public String getContent() {
        return this.contenu;
    }
    
    /**
     * Modifie le contenu du rappel.
     *
     * @param contenu le nouveau contenu du rappel
     */
    public void setContent(String contenu) {
        this.contenu = contenu;
    }
    
    /**
     * Renvoie le thème associé au rappel.
     *
     * @return le thème associé au rappel
     */
    public Theme getTheme() {
        return this.theme;
    }
    
    /**
     * Modifie le thème associé au rappel.
     *
     * @param theme le nouveau thème associé au rappel
     */
    public void setTheme(Theme theme) {
        this.theme = theme;
    }
    
    /**
     * Renvoie le rang du rappel pour l'ordonnancement.
     *
     * @return le rang du rappel
     */
    public int getRank() {
        return this.rang;
    }
    
    /**
     * Modifie le rang du rappel pour l'ordonnancement.
     *
     * @param rang le nouveau rang du rappel
     */
    public void setRank(int rang) {
        this.rang = rang;
    }
    
    /**
     * Renvoie le titre du rappel.
     *
     * @return le titre du rappel
     */
    @Override
    public String toString() {
        return this.titre;
    }
}
