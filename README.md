# TP Bibliothèque Java

Ce projet est le TP de gestion d'une bibliothèque en Java (DUT Génie Informatique).  
Il permet de gérer les livres, les membres et les prêts avec validations strictes et suivi des statuts.

---

## 📂 Structure du projet

TP_Concevoir un domaine Bibliotheque/  
├─ src/  
│ └─ main/  
│    └─ java/  
│       └─ com/  
│          └─ bibliotheque/  
│             ├─ Book.java  
│             ├─ Email.java  
│             ├─ Isbn.java  
│             ├─ Library.java  
│             ├─ Loan.java  
│             ├─ LoanStatus.java  
│             ├─ Main.java  
│             └─ Member.java  
├─ pom.xml  
├─ README.md  
└─ .gitignore

---

## 📝 Description des classes

- **Book**  
  - Champs : Isbn isbn, String title, String author, int publicationYear  
  - Validations (non-null, année plausible). equals() basé sur ISBN.

- **Isbn**  
  - Objet valeur représentant un ISBN (supporte ISBN-10 et ISBN-13).  
  - Validation par checksum. equals(), hashCode(), toString().

- **Email**  
  - Objet valeur représentant une adresse e‑mail valide (regex).  
  - Comparaison insensible à la casse.

- **Member**  
  - Champs : int id, String fullName, Email email, LocalDate registrationDate.  
  - equals() basé sur l'ID.

- **Loan**  
  - Champs : Book book, Member member, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, LoanStatus status.  
  - Statuts : ONGOING, LATE, RETURNED. Méthodes pour mettre à jour le statut et retourner un livre.

- **LoanStatus**  
  - Enum : ONGOING, LATE, RETURNED.

- **Library**  
  - Gère collections de livres, membres et prêts. Prévention des doublons, création et consultation des prêts.

- **Main**  
  - Classe d'exécution / tests manuels (main) pour valider le comportement.

---

## ⚙️ Compiler et exécuter (Windows) — avec Maven

Prérequis : Maven 3.6+ et Java 11+

Depuis la racine du projet (où se trouve pom.xml) :

- Compiler :
  ```
  mvn clean compile
  ```

- Exécuter :
  ```
  mvn exec:java -Dexec.mainClass="com.bibliotheque.Main"
  ```

- Packager (créer un JAR) :
  ```
  mvn clean package
  ```

---

## 📦 Installation des dépendances

Les dépendances sont définies dans `pom.xml`. Maven les télécharge automatiquement lors de la compilation.

---
