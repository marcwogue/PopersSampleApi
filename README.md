# 🚀 Popers API

Une API REST développée avec **Spring Boot**, **PostgreSQL**, **JPA** et **Lombok**, permettant de gérer des produits (CRUD : Create, Read, Update, Delete).  
Chaque produit possède un **id**, un **nom**, un **prix** et une **description**.

---

## 📖 Description

Ce projet est une première approche du développement backend avec Spring Boot.  
Il expose des endpoints REST pour effectuer des opérations CRUD sur une base de données PostgreSQL.

Fonctionnalités principales :
- ➕ Ajouter un produit  
- 📄 Récupérer la liste des produits ou un produit par ID  
- ✏️ Mettre à jour un produit  
- ❌ Supprimer un produit  

---

## ⚙️ Prérequis

Avant de lancer le projet, assurez-vous d’avoir installé :
- [Java JDK 17+](https://adoptium.net/) ou [OpenJDK](https://openjdk.org/)
- [Maven](https://maven.apache.org/)
- [PostgreSQL](https://www.postgresql.org/)

---

## 🛠️ Installation & Initialisation en local

1. **Cloner le projet**
    ```bash
    git clone https://github.com/ton-compte/ton-repo.git
    cd ton-repo
   ```
2. **Configurer la base de données PostgreSQL**

- Créer une basepopers

-  configurer la connexion dans le fichier application.propriete

- Exemple de commandes :

```SQL

Copier le code
CREATE DATABASE popers;
```

Vérifiez la configuration dans ``` src/main/resources/application.properties```

propriétés

Copier le code
spring.datasource.url=```jdbc:postgresql://localhost:5432/popers```
spring.datasource.username= ```votre username postgres```
spring.datasource.password=```votre password postgres```
spring.jpa.hibernate.ddl-auto=```update```
Lancer le projet

```frapper
mvn spring-boot:run
```

Tester l'API
Par défaut, l'application tourne sur http://localhost:8080.


📂 Structure du projet
```frapper

src/
 ├─ main/
 │   ├─ java/com/example/popers
 │   │   ├─ controller/   # REST Controllers
 │   │   ├─ model/        # Entités JPA
 │   │   ├─ repository/   # Repositories JPA
 │   │   └─ service/      # Logique métier
 │   └─ resources/
 │       └─ application.properties
 └─ test/                 
 ```
## 👨‍💻 À propos du développeur
Ce projet a été développé par **Jean Marc Wogue Deffo 🎯**

Étudiant en **ICT4D** à l'Université de Yaoundé 1

Passionné par **le développement web front end et backend**

Compétences : **JavaScript,  React, Next,TailwindCSS, PostgreSQL, Java, Spring Boot,**

### 📫 Contact : marc.wogue@gmail.com

🙏 Remerciements

##  Licence
Ce projet est libre d'utilisation 