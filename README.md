# 🚨 SOS Intervention

## 📌 Présentation du projet

**SOS Intervention** est une application mobile Android développée dans le cadre du mini-projet de Développement Mobile (3ème BI – FSEGT).

L'objectif de cette application est de faciliter la recherche et le contact avec des experts spécialisés dans les interventions à domicile. Elle permet aux utilisateurs de consulter les experts disponibles, de découvrir leurs informations et de demander un devis facilement.

## 🎯 Objectifs du projet

- Faciliter la recherche d'experts à domicile.
- Afficher les informations et les tarifs des intervenants.
- Filtrer les experts selon leur disponibilité.
- Permettre un contact rapide avec les experts.
- Faciliter la localisation des intervenants et les demandes de devis.

## ⚙️ Fonctionnalités principales

### 1. Liste des experts
- Affichage de la liste des experts.
- Présentation du nom, de la spécialité et du tarif horaire.
- Indication de la disponibilité avec un indicateur visuel.

### 2. Filtrage des experts
- Possibilité d'afficher uniquement les experts disponibles.
- Mise à jour dynamique de la liste selon le filtre sélectionné.

### 3. Détails d'un expert
- Affichage du profil complet de chaque expert.
- Présentation de ses coordonnées, de sa spécialité et de son tarif.
- Affichage de son numéro dans la liste.

### 4. Actions disponibles
- **Appeler :** contacter directement l'expert.
- **Localiser :** afficher sa position sur une carte.
- **Demander un devis :** envoyer une demande par e-mail.

## 🛠️ Technologies utilisées

- **Android Studio** : environnement de développement.
- **Java** : langage de programmation.
- **XML** : conception des interfaces graphiques.
- **ListView** : affichage de la liste des experts.
- **ArrayAdapter** : gestion personnalisée des éléments de la liste.
- **Intent** : navigation entre les activités et communication avec les applications externes.

## 📂 Structure du projet

- `MainActivity.java` : affichage de la liste et gestion du filtre.
- `Expert.java` : classe représentant un expert.
- `ExpertAdapter.java` : adaptation et personnalisation de la liste.
- `DetailActivity.java` : affichage des détails et gestion des actions.
- `activity_main.xml` : interface principale.
- `item_expert.xml` : présentation d'un expert dans la liste.
- `activity_detail.xml` : interface des détails d'un expert.
- `AndroidManifest.xml` : configuration de l'application.

## 👥 Membres du groupe

| Nom et prénom | Groupe |
|---|---|
| Rayen Farhati | A06 |
| Koussay Harrazi | A03 |
| Olfa Maalej | A03 |

## 🚀 Installation et exécution

1. Cloner ou télécharger le dépôt GitHub.
2. Ouvrir le projet avec Android Studio.
3. Attendre la synchronisation de Gradle.
4. Connecter un appareil Android ou lancer un émulateur.
5. Exécuter l'application avec le bouton **Run**.

## 🎓 Cadre académique

- **Établissement :** FSEGT
- **Spécialité :** 3ème année BI
- **Module :** Développement Mobile
- **Année universitaire :** 2026–2027

---

*Projet académique réalisé dans le cadre du mini-projet de Développement Mobile.*
