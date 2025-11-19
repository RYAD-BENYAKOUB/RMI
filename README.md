📌 README.md — Calculatrice Java RMI (Client/Serveur + GUI)
# 🧮 Calculatrice Java — Architecture Client/Serveur avec RMI + Interface Graphique

Une application de **calculatrice distribuée** développée en Java utilisant **RMI (Remote Method Invocation)**.  
Le projet suit une architecture **Client/Serveur** et inclut une **interface graphique (GUI)** pour une utilisation simple et intuitive.

---

## 🚀 Fonctionnalités

- Opérations arithmétiques : **Addition, Soustraction, Multiplication, Division**
- Architecture **Client/Serveur avec Java RMI**
- Interface graphique (Swing ou JavaFX selon ton implémentation)
- Communication distante entre le client et le serveur
- Gestion des erreurs (division par zéro, saisie invalide…)
- Code structuré et facilement extensible

---

## 🧱 Architecture du projet



📁 JAVA-RMI-CALCULATRICE
│
├── 📂 server
│ ├── CalculatorServer.java
│ ├── CalculatorImpl.java
│ ├── CalculatorInterface.java
│ └── ...
│
├── 📂 client
│ ├── CalculatorClient.java
│ ├── CalculatorGUI.java
│ └── ...
│
└── README.md


---

## 🖥️ Composants

### 🔹 **Serveur RMI**

- Implémente les méthodes de calcul dans `CalculatorImpl`
- Enregistre l'objet distant dans le **registry RMI**
- Attend les requêtes des clients
- Gère la logique métier (calculs)

### 🔹 **Client**

- Appelle les méthodes distantes via RMI
- Affiche une **interface graphique**
- Envoie les données au serveur et reçoit les résultats

### 🔹 **GUI (Interface Graphique)**

- Boutons : `+`, `-`, `*`, `/`, `=`, `C`
- Saisie des nombres via champ textuel ou boutons
- Affichage dynamique des résultats

---

## 🛠️ Technologies utilisées

- **Java RMI**
- **Java Swing** (ou JavaFX si précisé)
- **Architecture Client/Serveur**
- **Threads (si nécessaire)**

---

## ▶️ Lancer l'application

### 1️⃣ Compiler le projet

```bash
javac */*.java

2️⃣ Démarrer le registre RMI
rmiregistry 1099


➡️ Laisser cette fenêtre ouverte.

3️⃣ Lancer le serveur
java server.CalculatorServer

4️⃣ Lancer le client
java client.CalculatorClient


La fenêtre GUI va s’ouvrir automatiquement.

⚙️ Configuration

Le client doit connaître l’adresse IP du serveur :

String rmiUrl = "rmi://127.0.0.1:1099/CalculatorService";


➡️ Pour un réseau local, remplacer 127.0.0.1 par l’IP du serveur.

📡 Fonctionnement interne

Le serveur crée une instance de CalculatorImpl

Il l’enregistre dans le registre RMI sous un nom public

Le client récupère la référence distante via Naming.lookup()

Les appels (ex: add(5, 2)) sont envoyés au serveur

Le serveur calcule et retourne le résultat

L'interface graphique affiche la réponse

📌 Améliorations possibles

Ajout d’historique des calculs

Mode scientifique (sin, cos, tan, log…)

Ajout du multi-client avec logs

Sécurisation RMI (SSL)

Conversion en JavaFX avec animations

👨‍💻 Auteur

Projet réalisé par Mohammed Ryad Benyakoub
📧 Contact : ryadbenyakoub@gmail.com

📜 Licence

Libre pour étude, modification et amélioration.
