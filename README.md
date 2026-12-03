# 🧾 Application Web de Gestion des Factures

## 📌 Présentation du projet

**Gestion des factures** est une application web développée avec Java EE permettant aux employés de gérer leurs clients et leurs factures de manière simple et organisée.

Chaque employé peut s'authentifier, gérer ses propres clients, créer des factures, ajouter des lignes de facturation et consulter les factures enregistrées.

Ce projet a été réalisé dans le cadre d'un travail pratique en binôme.

## 🎯 Objectifs du projet

- Faciliter la gestion des clients.
- Simplifier la création et le suivi des factures.
- Assurer la séparation des données entre les employés.
- Organiser le code selon l'architecture MVC.
- Mettre en pratique la programmation Java EE et la persistance des données avec Hibernate.

## ⚙️ Fonctionnalités principales

### 🔐 Authentification
- Connexion des employés.
- Gestion des sessions.
- Déconnexion sécurisée.
- Protection des pages nécessitant une authentification.

### 👥 Gestion des clients
- Ajouter un nouveau client.
- Consulter la liste des clients.
- Modifier les informations d'un client.
- Supprimer un client.

### 🧾 Gestion des factures
- Créer une facture pour un client.
- Ajouter plusieurs lignes à une facture.
- Calculer le montant total de la facture.
- Consulter la liste des factures.
- Consulter les détails d'une facture.
- Supprimer une facture.

## 🏗️ Architecture du projet

L'application adopte l'architecture **MVC (Model - View - Controller)** afin de séparer les responsabilités et faciliter la maintenance du code.

```text
gestion-factures-jee/
│
├── src/main/java/
│   └── com/gestionfactures/
│       │
│       ├── model/
│       │   ├── Employe.java
│       │   ├── Client.java
│       │   ├── Facture.java
│       │   └── LigneFacture.java
│       │
│       ├── dao/
│       │   ├── EmployeDAO.java
│       │   ├── ClientDAO.java
│       │   └── FactureDAO.java
│       │
│       ├── service/
│       │   ├── EmployeService.java
│       │   ├── ClientService.java
│       │   └── FactureService.java
│       │
│       ├── controller/
│       │   ├── LoginServlet.java
│       │   ├── ClientServlet.java
│       │   └── FactureServlet.java
│       │
│       └── util/
│           └── HibernateUtil.java
│
├── src/main/webapp/
│   ├── WEB-INF/
│   │   └── web.xml
│   │
│   ├── login.jsp
│   ├── clients.jsp
│   ├── factures.jsp
│   └── ...
│
├── pom.xml
└── README.md
```

### Description des couches

| Couche | Responsabilité |
|---|---|
| Model | Représente les entités et leurs relations. |
| DAO | Gère les opérations d'accès à la base de données. |
| Service | Contient la logique métier de l'application. |
| Controller | Traite les requêtes HTTP avec les Servlets. |
| View | Affiche les interfaces utilisateur avec JSP. |
| Util | Contient les classes utilitaires, notamment la configuration Hibernate. |

## 🛠️ Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 21 | Langage de programmation |
| Java EE (Jakarta EE) | Développement web |
| Servlets | Gestion des requêtes HTTP |
| JSP | Interfaces utilisateur |
| JSTL | Gestion de la logique d'affichage |
| Hibernate | Mapping objet-relationnel (ORM) |
| MySQL 8.4 | Système de gestion de base de données |
| Maven | Gestion des dépendances et construction du projet |
| Apache Tomcat 10.1 | Serveur web |
| Docker | Exécution du serveur MySQL |
| IntelliJ IDEA | Environnement de développement |
| Git & GitHub | Gestion de versions et collaboration |

## 🗄️ Modèle de données

L'application repose sur quatre entités principales :

- **Employe** : représente un utilisateur de l'application.
- **Client** : représente un client associé à un employé.
- **Facture** : représente une facture créée par un employé pour un client.
- **LigneFacture** : représente un article ou un service associé à une facture.

### Relations entre les entités

- Un employé peut gérer plusieurs clients.
- Un employé peut créer plusieurs factures.
- Un client peut posséder plusieurs factures.
- Une facture contient plusieurs lignes de facturation.

Les relations entre les entités sont gérées avec les annotations JPA/Hibernate.

## 🚀 Installation et exécution

### Prérequis

Avant de lancer le projet, il faut installer :

- JDK 21
- Apache Maven
- Apache Tomcat 10.1
- MySQL 8.4
- IntelliJ IDEA

### 1. Cloner le repository

```bash
git clone https://github.com/Ghizlane-g/gestion-factures-jee.git
```

### 2. Accéder au projet

```bash
cd gestion-factures-jee
```

### 3. Configurer la base de données

Créer une base de données MySQL :

```sql
CREATE DATABASE gestion_factures;
```

Configurer ensuite les paramètres de connexion à la base de données dans la configuration Hibernate.

URL JDBC :

```text
jdbc:mysql://localhost:3306/gestion_factures
```

### 4. Compiler le projet

```bash
mvn clean install
```

### 5. Déployer l'application

Déployer le fichier WAR généré dans le dossier `webapps` de Tomcat, puis démarrer le serveur.

Accéder à l'application depuis le navigateur :

```text
http://localhost:8080/gestion-factures-jee/
```

## 👩‍💻 Réalisation

Projet réalisé en binôme dans le cadre de la formation d'ingénieur à l'École Nationale des Sciences Appliquées d'Agadir (ENSA Agadir).

**Développement :**
- Ghizlane fattour
- Hajar harmatallah

**Dépôt GitHub :**

https://github.com/Ghizlane-g/gestion-factures-jee.git

## 📚 Concepts mis en pratique

- Architecture MVC.
- Programmation orientée objet (POO).
- Java EE et développement web.
- Gestion des sessions HTTP.
- Hibernate et JPA.
- Relations entre entités.
- DAO et Service Pattern.
- Gestion des bases de données relationnelles.
- Gestion de versions avec Git et GitHub.
