# Base de données

Ce dossier contient les scripts SQL pour la gestion de la base de données.

## Structure du dossier

### Scripts de création

- **[tables.sql](tables.sql)**  
  Script de création des tables de la base de données. Définit la structure des tables `theme`, `rappel` et `configuration`.

### Scripts de données

- **[data.sql](data.sql)**  
  Script d'insertion des données par défaut. Contient les thèmes initiaux, quelques rappels de test et la configuration par défaut de l'application.

### Scripts de maintenance

- **[drop.sql](drop.sql)**  
  Script de suppression de toutes les tables. Permet de réinitialiser complètement la base de données.

- **[remove_unique_nom.sql](remove_unique_nom.sql)**  
  Script de migration pour supprimer la contrainte `unique_nom` de la table `theme`. À exécuter si la base de données existe déjà avec l'ancienne contrainte.

## Ordre d'exécution recommandé

1. `tables.sql` - Créer la structure de la base de données
2. `data.sql` - Insérer les données par défaut

Pour réinitialiser la base de données :
1. `drop.sql` - Supprimer toutes les tables
2. `tables.sql` - Recréer la structure
3. `data.sql` - Réinsérer les données

