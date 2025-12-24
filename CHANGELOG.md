# Changelog - MyNotes

Toutes les modifications notables de ce projet seront documentées dans ce fichier.

Le format est basé sur [Keep a Changelog](https://keepachangelog.com/fr/1.0.0/),
et ce projet adhère au [Semantic Versioning](https://semver.org/lang/fr/).

## [1.0.0] - 2024-12-24

### Ajouté
- ✅ Classe modèle `Note.java` avec tous les attributs requis
- ✅ Adaptateur personnalisé `NoteAdapter.java` héritant de `BaseAdapter`
- ✅ Activité principale `NoteListActivity.java` avec ListView
- ✅ Activité d'ajout `AddNoteActivity.java` avec formulaire complet
- ✅ Activité de détails `DetailsNoteActivity.java` pour l'affichage
- ✅ Layouts XML pour toutes les activités :
  - `activity_note_list.xml` : Interface principale
  - `activity_add_note.xml` : Formulaire d'ajout
  - `activity_details_note.xml` : Affichage des détails
  - `item_note.xml` : Template d'élément de liste
- ✅ Système de couleurs par priorité (Basse/Moyenne/Haute)
- ✅ Validation des champs obligatoires
- ✅ Navigation entre activités via Intents explicites
- ✅ Pattern ViewHolder pour optimiser les performances
- ✅ Documentation complète :
  - README.md avec description complète
  - ARCHITECTURE.md avec diagrammes et explications
  - GUIDE_DEVELOPPEMENT.md pour les développeurs
  - DOCUMENTATION_API.md avec l'API complète
  - CHANGELOG.md pour l'historique
- ✅ Commentaires JavaDoc dans tout le code
- ✅ Configuration AndroidManifest.xml
- ✅ Nom de l'application "MyNotes"

### Caractéristiques Techniques
- Support Android API 24+ (Android 7.0 Nougat)
- Target SDK 36 (Android 14+)
- Java 11
- Architecture MVC simple et pédagogique
- Code commenté et documenté

### Documentation
- README.md professionnel avec toutes les sections
- Documentation technique complète
- Guide de développement détaillé
- Documentation API complète

---

## [Unreleased]

### À venir (Améliorations possibles)
- Persistance des données avec SQLite/Room
- Modification et suppression de notes
- Filtrage par priorité
- Recherche de notes
- Notifications
- Partage de notes
- Thème sombre/clair
- Export/Import de notes

---

## Types de modifications

- **Ajouté** : Nouvelles fonctionnalités
- **Modifié** : Changements dans les fonctionnalités existantes
- **Déprécié** : Fonctionnalités qui seront bientôt supprimées
- **Supprimé** : Fonctionnalités supprimées
- **Corrigé** : Corrections de bugs
- **Sécurité** : Corrections de vulnérabilités

