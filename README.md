# Papillon 🦋

Bienvenue sur notre projet **"Papillon"**, une application de gestion de rappels avec interface graphique. Ce projet a été réalisé dans le cadre de la SAE 3.1 de l'IUT Sénart-Fontainebleau.

## Table des matières

- [Introduction](#introduction)
- [Structure du projet](#structure-du-projet)
- [Compilation et exécution](#compilation-et-exécution)
- [Nettoyage des fichiers](#nettoyage-des-fichiers-)
- [Rapport d'avancement](#rapport-davancement)

---

## Introduction

Papillon est une application de gestion de rappels qui permet de :

- Créer, modifier et supprimer des rappels
- Organiser les rappels par thèmes personnalisables
- Filtrer les rappels selon les thèmes
- Personnaliser l'apparence (police, taille, accessibilité)
- Déplacer les rappels dans la liste pour réorganiser l'ordre

Ce projet a été développé en **Java** avec **Swing** pour l'interface graphique et **MariaDB** pour base de données

---

## Structure du projet 

````
.
├── Database                # Scripts SQL pour la base de données
├── Documentation           # Sujet et rapport
├── lib                     # Bibliothèque MariaDB pour la connexion à la BDD
├── ressources              # Ressources : images
├── src                     # Code source du projet
├── Makefile                # Automatisation de la compilation
├── Manifest.MF             # Manifest pour le fichier JAR
└── README.md               # Ce fichier
````

---

## Compilation et exécution 

### Pré-requis

- **MariaDB** (serveur de base de données)
- **MariaDB client** (inclus dans le répertoire `lib`)

### Configuration de la base de données

Avant de lancer l'application, assurez-vous que MariaDB est installé et configuré. Les scripts SQL sont disponibles dans le répertoire `Database/`.

### Compilation

Utilisez le fichier `Makefile` pour compiler le projet :

```bash
make
```

### Création du fichier `.jar`

Vous pouvez générer une archive exécutable :

```bash
make jar
```

### Exécution

Pour lancer le programme, utilisez la commande suivante :

```bash
make run
```

ou 

Avec l'archive .jar :

```bash
java -cp papillon.jar:lib/mariadb-java-client-3.3.2.jar fr.sarahmaylee.papillon.Main
```



---

## Génération de la documentation 

La documentation du code source est générée via **Javadoc**. Utilisez :

```bash
make javadoc
```


---

## Nettoyage des fichiers 

Pour supprimer les fichiers temporaires et la documentation générée :

```bash
make clean
```

--- 

## Rapport d'avancement 

Le rapport d'avancement du projet est disponible dans le dossier `Documentation`. Accédez-y directement ici : [Rapport d'avancement](./Documentation/Rapport_SAE31_2025.pdf).

---

