-- Script pour supprimer la contrainte unique_nom de la table theme
-- À exécuter si la base de données existe déjà avec l'ancienne contrainte

ALTER TABLE theme DROP INDEX unique_nom;

