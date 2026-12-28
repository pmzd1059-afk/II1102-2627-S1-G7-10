# Smart Mobility Manager

## 1. Informations générales

- Établissement : ISEP
- Module : II.1102 – Algorithmique et Programmation Java
- Année universitaire : 2026-2027
- Semestre : S1
- Groupe : G7E
- Équipe : 10
- Version cible actuelle : v0.1

## 2. Membres de l'équipe

| Nom et prénom | Identifiant GitHub |
|---|---|
| Zefack Djogue Paige Megane | pmzd1059-afk |
| Feune Moguem Ange Maurren | angefeune2-droid |
| Elois Bibard | Bibard-E |

## 3. Présentation du projet

Smart Mobility Manager est une application de gestion
de flottes de véhicules de mobilité urbaine partagée.

Elle a pour objectif de permettre à un opérateur de gérer
plusieurs flottes de véhicules, de superviser les stations,
de suivre les trajets des usagers et d'analyser les
performances du service.

L'application concerne différents types de véhicules,
notamment les vélos classiques, les vélos électriques,
les trottinettes électriques et les scooters électriques.

Elle proposera une interface graphique ergonomique
permettant de consulter, gérer et analyser les données
relatives à la mobilité partagée.

## 4. Objectifs du projet

- Gérer plusieurs flottes, stations et véhicules.
- Enregistrer et consulter les trajets des usagers.
- Suivre l'état des véhicules et leur niveau de batterie.
- Gérer les opérations de maintenance.
- Visualiser les données à travers des graphiques.
- Comparer les stations, les flottes et les véhicules.
- Estimer les recettes et les coûts d'exploitation.
- Estimer les émissions de CO2 évitées.
- Proposer des analyses pertinentes.

## 5. Fonctionnalités prévues

### 5.1. Gestion des flottes, stations et véhicules

- Création, modification et suppression des flottes.
- Création, modification et suppression des stations.
- Création, modification et suppression des véhicules.
- Clonage des stations et des flottes.
- Rééquilibrage des véhicules entre les stations.
- Suivi de la disponibilité des véhicules.
- Gestion de la capacité des stations.
- Suivi de la batterie et de la maintenance.

### 5.2. Gestion des trajets

- Enregistrement manuel des trajets.
- Consultation de l'historique des trajets.
- Importation des données depuis des fichiers CSV.
- Génération automatique de données de test.
- Gestion des stations de départ et d'arrivée.
- Enregistrement des distances, horaires et prix.
- Vérification des règles de gestion des trajets.

### 5.3. Tableau de bord

- Nombre de trajets par jour, mois et année.
- Estimation des recettes.
- Taux d'occupation des stations.
- Identification des stations pleines ou vides.
- Suivi des véhicules en panne ou en maintenance.
- Alertes concernant les batteries faibles.
- Indicateurs de performance.

### 5.4. Visualisation graphique

- Courbes d'évolution du nombre de trajets.
- Courbes d'évolution des recettes.
- Histogrammes de fréquentation.
- Comparaison des stations et des flottes.
- Répartition des trajets par type de véhicule.
- Carte des stations selon leur taux de remplissage.

### 5.5. Analyse des données

- Identification des stations les plus utilisées.
- Identification des pics de demande.
- Analyse des pannes des véhicules.
- Comparaison de la rentabilité des véhicules.
- Estimation des émissions de CO2 évitées.

### 5.6. Persistance des données

- Sauvegarde des données.
- Chargement des données enregistrées.
- Conservation des informations entre deux exécutions.

### 5.7. Fonctionnalités optionnelles

Les fonctionnalités optionnelles seront étudiées
en fonction de l'avancement du projet.

- Intégration d'API externes.
- Détection d'anomalies.
- Prévision de la demande.
- Simulation des trajets.
- Recommandations de rééquilibrage.

## 6. Technologies et outils

| Technologie | Utilisation |
|---|---|
| Java | Langage de programmation principal |
| JavaFX | Développement de l'interface graphique |
| Maven | Gestion des dépendances et compilation |
| JUnit 5 | Tests unitaires |
| Git | Gestion des versions |
| GitHub | Collaboration et suivi du projet |
| IntelliJ IDEA | Environnement de développement |
| UML | Modélisation et conception |
| CSV | Importation des données |

Le choix de la technologie de persistance des données
sera défini par l'équipe.

## 7. Arborescence du projet

    Smart-Mobility-Manager/
    ├── README.md
    ├── IA.md
    ├── .gitignore
    ├── pom.xml
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   └── resources/
    │   └── test/
    │       └── java/
    ├── data/
    └── docs/
        ├── uml/
        └── rapport/

## 8. Installation et compilation

### 8.1. Prérequis

- JDK compatible avec la configuration du pom.xml.
- Apache Maven.
- Git.
- IntelliJ IDEA (recommandé).

### 8.2. Clonage du dépôt

    git clone URL_DU_DEPOT_GITHUB

Ouvrir ensuite le dossier du projet dans IntelliJ IDEA.

### 8.3. Compilation du projet

Depuis la racine du projet, exécuter :

    mvn clean compile

### 8.4. Exécution des tests

    mvn test

### 8.5. Construction du projet

    mvn clean package

### 8.6. Exécution de l'application

Les instructions de lancement seront complétées après
la configuration de JavaFX et de la classe principale.

## 9. Organisation du travail

Le développement du projet repose sur une collaboration
entre les trois membres de l'équipe.

Chaque fonctionnalité est développée sur une branche
dédiée avant son intégration dans la branche principale.

Les tâches sont suivies à l'aide des Issues GitHub.

Les modifications sont intégrées à la branche main
par des Pull Requests relues et approuvées par un
autre membre de l'équipe.

Chaque membre réalise régulièrement des commits
avec des messages clairs et explicites.

## 10. Planning et versions du projet

| Version | Contenu attendu | Date limite |
|---|---|---|
| v0.1 | Modélisation UML, squelette Maven et README initial | 08/01/2027 |
| v0.5 | Gestion des flottes, stations, véhicules, trajets, persistance et premières vues JavaFX | 08/01/2027 |
| v1.0 | Application finale, tests et document technique | 14/01/2027 |
| Soutenance | Présentation et démonstration du projet | 15/01/2027 |

## 11. État d'avancement

- [x] Création du dépôt GitHub.
- [x] Création de l'arborescence du projet.
- [x] Création du fichier IA.md.
- [x] Rédaction du README initial.
- [ ] Vérification de la configuration Maven.
- [ ] Modélisation UML.
- [ ] Gestion des flottes.
- [ ] Gestion des stations.
- [ ] Gestion des véhicules.
- [ ] Gestion des trajets.
- [ ] Persistance des données.
- [ ] Développement de l'interface graphique.
- [ ] Création du tableau de bord.
- [ ] Visualisation graphique.
- [ ] Analyse des données.
- [ ] Tests unitaires.
- [ ] Rédaction du document technique.
- [ ] Publication de la version finale.

## 12. Utilisation de l'intelligence artificielle

L'utilisation de l'intelligence artificielle est
encadrée conformément aux consignes pédagogiques
du module II.1102.

Toutes les utilisations sont consignées dans le
fichier [IA.md](IA.md).

Les contributions générées par l'IA sont vérifiées,
comprises et, si nécessaire, corrigées par les membres
de l'équipe avant leur intégration au projet.

## 13. Documentation

- Diagrammes UML : `docs/uml/`
- Document technique : `docs/rapport/`
- Données d'exemple : `data/`
- Journal d'utilisation de l'IA : `IA.md`

## 14. Limites actuelles

Le projet est actuellement en phase de conception
et d'initialisation.

Les fonctionnalités présentées dans ce document
correspondent aux objectifs de développement et
ne sont pas encore toutes implémentées.

Cette section sera actualisée à chaque version.
