# GestionSTG – Application de Gestion des Stages

## Présentation du projet

**GestionSTG** est une application desktop développée en Java permettant de faciliter la gestion et le suivi des stages au sein d'un établissement ou d'une organisation.

L'application centralise les informations relatives aux stagiaires, aux encadrants, aux absences, aux évaluations et aux rapports de stage.

## Fonctionnalités principales

- **Gestion des stagiaires :** ajout, consultation et gestion des informations des stagiaires.
- **Gestion des encadrants :** suivi des encadrants et de leurs informations.
- **Gestion des absences :** enregistrement et suivi des absences.
- **Gestion des évaluations :** gestion des évaluations des stagiaires.
- **Gestion des rapports :** suivi des rapports de stage.
- **Gestion du rendement :** consultation des informations liées au rendement.
- **Authentification :** accès à l'application via une interface de connexion.

## Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java | Langage de programmation |
| Java Swing | Interface graphique |
| NetBeans | Environnement de développement |
| Apache Ant | Construction du projet |
| Oracle Database XE | Système de gestion de base de données |
| JDBC | Connexion à la base de données |

## Architecture du projet

```text
gestionSTG/
├── documents/
├── nbproject/
├── src/
│   ├── Projet/
│   │   └── ConnectionProvider.java
│   ├── gestionstg/
│   │   ├── Absence.java
│   │   ├── Encadrant.java
│   │   ├── Evaluation.java
│   │   ├── Rapport.java
│   │   ├── Stage.java
│   │   ├── Stagiaires.java
│   │   └── Interfaces graphiques (.java / .form)
│   └── image/
├── build.xml
├── manifest.mf
└── README.md
```

## Prérequis

- JDK compatible avec le projet.
- Apache NetBeans.
- Oracle Database XE.
- Pilote JDBC Oracle.

## Installation et exécution

1. Cloner le dépôt :

```bash
git clone https://github.com/Mifdal1990/gestionSTG.git
```

2. Ouvrir le projet dans NetBeans.

3. Configurer la connexion à Oracle Database XE selon votre environnement.

4. Vérifier que le pilote JDBC Oracle est disponible dans les bibliothèques du projet.

5. Compiler et exécuter le projet depuis NetBeans.

## Objectif du projet

Ce projet a pour objectif de simplifier la gestion administrative des stages, d'améliorer le suivi des stagiaires et de centraliser les informations nécessaires au bon déroulement de leur période de stage.

## Auteur

**Mifdal Haytam**

GitHub : [@Mifdal1990](https://github.com/Mifdal1990)

---

*Projet académique – Application de gestion des stages.*
