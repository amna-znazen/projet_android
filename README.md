Bibliothèque Manager
Application Android développée avec Java et SQLite permettant la gestion d'une bibliothèque personnelle.

🎯 Objectif
L'objectif de ce projet est de permettre aux utilisateurs de gérer efficacement leurs livres, suivre leur progression de lecture et organiser leurs ouvrages favoris.

🚀 Fonctionnalités
📖 Gestion des livres
Ajouter un livre
Afficher tous les livres
Rechercher un livre
Modifier un livre
Supprimer un livre
📊 Suivi de lecture
Nombre total de pages
Pages lues
Pourcentage de progression
Statut du livre :
En attente
En cours
Terminé
⭐ Fonctionnalités avancées
Note sur 5 étoiles
Livre Favori ❤️
Description du livre
Statistiques de lecture
Système de trophées 🏆
🏆 Trophées
🥉 Lecteur Débutant
🥈 Lecteur Confirmé
🥇 Lecteur Expert
🛠 Technologies utilisées
Java
Android Studio
SQLite
Android SDK
📂 Structure du projet
com.example.projettp

│
├── WelcomeActivity
├── MenuActivity
├── AddBookActivity
├── ViewBooksActivity
├── SearchBookActivity
├── UpdateBookActivity
├── DeleteBookActivity
├── FavorisActivity
│
└── DatabaseHelper
🗄 Base de données
Table : livre

Champ	Type
id	INTEGER
titre	TEXT
auteur	TEXT
pages_total	INTEGER
pages_lues	INTEGER
statut	TEXT
description	TEXT
note	INTEGER
favori	INTEGER
📱 Captures d'écran
Écran d'accueil
Menu principal
Ajouter un livre
Liste des livres
Recherche
Modification
Favoris
Statistiques
🔧 Installation
Cloner le dépôt :
git clone https://github.com/votre-compte/BibliothequeManager.git
Ouvrir le projet avec Android Studio.

Exécuter l'application sur un émulateur Android ou un appareil physique.

✅ Résultats
Cette application permet :

Une gestion complète des livres
Un suivi de progression de lecture
L'organisation des livres favoris
Une visualisation des statistiques
Une expérience utilisateur simple et intuitive
👨‍💻 Auteur
Nom : Votre Nom

Projet réalisé dans le cadre d'un projet Android utilisant Java et SQLite.
