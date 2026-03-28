package fr.sarahmaylee.papillon.services;

import java.sql.SQLException;

import fr.sarahmaylee.papillon.dao.ReminderDAO;
import fr.sarahmaylee.papillon.entities.Reminder;

/**
 * La classe <code>ReminderService</code> fournit les services métier pour la gestion des rappels.
 * Elle encapsule la logique métier et délègue l'accès aux données au ReminderDAO.
 * 
 * @version 1.0
 * @author Sarah Maylee
 * @see Reminder
 * @see ReminderDAO
 */
public class ReminderService {
    
    /**
     * DAO pour accéder aux données des rappels.
     */
    private ReminderDAO daoRappel;
    
    /**
     * Constructeur de ReminderService.
     * Initialise le DAO des rappels.
     */
    public ReminderService() {
        this.daoRappel = new ReminderDAO();
    }
    
    /**
     * Récupère tous les rappels de la base de données.
     *
     * @return un tableau contenant tous les rappels
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Reminder[] getAllReminders() throws SQLException {
        return this.daoRappel.findAll();
    }
    
    /**
     * Récupère un rappel par son identifiant.
     *
     * @param identifiant l'identifiant du rappel recherché
     * @return le rappel trouvé ou null si aucun rappel ne correspond
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public Reminder getReminderById(int identifiant) throws SQLException {
        return this.daoRappel.findById(identifiant);
    }
    
    /**
     * Crée un nouveau rappel dans la base de données.
     *
     * @param rappel le rappel à créer
     * @return l'identifiant généré pour le rappel créé
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int createReminder(Reminder rappel) throws SQLException {
        return this.daoRappel.insert(rappel);
    }
    
    /**
     * Met à jour un rappel existant dans la base de données.
     *
     * @param rappel le rappel à mettre à jour
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void updateReminder(Reminder rappel) throws SQLException {
        this.daoRappel.update(rappel);
    }
    
    /**
     * Supprime un rappel de la base de données.
     *
     * @param identifiant l'identifiant du rappel à supprimer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void deleteReminder(int identifiant) throws SQLException {
        this.daoRappel.delete(identifiant);
    }
    
    /**
     * Échange les rangs de deux rappels dans le tableau et dans la base de données.
     *
     * @param rappels le tableau de rappels
     * @param indexPremier l'index du premier rappel
     * @param indexSecond l'index du second rappel
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    private void echangerRangs(Reminder[] rappels, int indexPremier, int indexSecond) throws SQLException {
        Reminder premier = rappels[indexPremier];
        Reminder second = rappels[indexSecond];
        
        int rangTemporaire = premier.getRank();
        premier.setRank(second.getRank());
        second.setRank(rangTemporaire);
        
        rappels[indexPremier] = second;
        rappels[indexSecond] = premier;
        
        this.daoRappel.update(premier);
        this.daoRappel.update(second);
    }
    
    /**
     * Déplace un rappel vers le haut dans la liste (diminue son rang).
     *
     * @param rappels le tableau de rappels
     * @param index l'index du rappel à déplacer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void moveReminderUp(Reminder[] rappels, int index) throws SQLException {
        if (index <= 0 || index >= rappels.length) {
            return;
        }
        
        this.echangerRangs(rappels, index, index - 1);
    }
    
    /**
     * Déplace un rappel vers le bas dans la liste (augmente son rang).
     *
     * @param rappels le tableau de rappels
     * @param index l'index du rappel à déplacer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void moveReminderDown(Reminder[] rappels, int index) throws SQLException {
        if (index < 0 || index >= rappels.length - 1) {
            return;
        }
        
        this.echangerRangs(rappels, index, index + 1);
    }
    
    /**
     * Déplace un rappel en utilisant son rang actuel (déjà connu).
     * Cette méthode est optimisée pour réduire les requêtes SQL.
     *
     * @param idRappel l'identifiant du rappel à déplacer
     * @param rangActuel le rang actuel du rappel (déjà connu, pas besoin de requête)
     * @param monter true pour monter, false pour descendre
     * @return l'identifiant du rappel voisin avec lequel l'échange a été fait, ou -1 si aucun échange
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int moveReminderById(int idRappel, int rangActuel, boolean monter) throws SQLException {
        // Calculer le rang du voisin
        int rangVoisin = monter ? rangActuel - 1 : rangActuel + 1;
        
        // Trouver l'ID du voisin (1 seule requete SELECT)
        int idVoisin = this.daoRappel.trouverIdParRang(rangVoisin);
        
        if (idVoisin != -1) {
            // Échanger les rangs directement (2 UPDATE dans une transaction)
            this.daoRappel.echangerRangs(idRappel, rangActuel, idVoisin, rangVoisin);
            return idVoisin;
        }
        
        return -1;
    }
    
    /**
     * Calcule le prochain rang disponible pour un nouveau rappel.
     *
     * @return le prochain rang disponible
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public int getNextRank() throws SQLException {
        Reminder[] rappels = this.daoRappel.findAll();
        if (rappels.length == 0) {
            return 0;
        }
        
        int rangMaximum = 0;
        for (Reminder rappel : rappels) {
            if (rappel.getRank() > rangMaximum) {
                rangMaximum = rappel.getRank();
            }
        }
        
        return rangMaximum + 1;
    }
    
    /**
     * Supprime tous les rappels associés à un thème donné.
     *
     * @param identifiantTheme l'identifiant du thème
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void deleteRemindersByTheme(int identifiantTheme) throws SQLException {
        this.daoRappel.deleteByTheme(identifiantTheme);
    }
    
    /**
     * Retire le thème de tous les rappels qui l'utilisent.
     *
     * @param identifiantTheme l'identifiant du thème à retirer
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public void removeThemeFromReminders(int identifiantTheme) throws SQLException {
        this.daoRappel.removeThemeFromReminders(identifiantTheme);
    }
    
    /**
     * Vérifie si un thème est utilisé par au moins un rappel.
     *
     * @param identifiantTheme l'identifiant du thème à vérifier
     * @return true si le thème est utilisé, false sinon
     * @throws SQLException en cas d'erreur d'accès à la base de données
     */
    public boolean isThemeUsed(int identifiantTheme) throws SQLException {
        return this.daoRappel.countByTheme(identifiantTheme) > 0;
    }
    
    /**
     * Récupère le DAO des rappels (pour accès direct aux méthodes de bas niveau).
     *
     * @return le DAO des rappels
     */
    public ReminderDAO getReminderDAO() {
        return this.daoRappel;
    }
}
