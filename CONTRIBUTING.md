# Guide de Contribution - MyNotes

Merci de votre intérêt pour contribuer à MyNotes ! Ce document fournit des lignes directrices pour contribuer au projet.

## 📋 Table des Matières

- [Code de Conduite](#code-de-conduite)
- [Comment Contribuer](#comment-contribuer)
- [Processus de Développement](#processus-de-développement)
- [Standards de Code](#standards-de-code)
- [Tests](#tests)
- [Documentation](#documentation)
- [Soumission de Modifications](#soumission-de-modifications)

## 📜 Code de Conduite

- Soyez respectueux et professionnel
- Acceptez les critiques constructives
- Aidez les autres à apprendre
- Respectez les opinions et les points de vue différents

## 🤝 Comment Contribuer

### Signaler un Bug

Si vous trouvez un bug :

1. Vérifiez qu'il n'a pas déjà été signalé dans les issues
2. Créez une nouvelle issue avec :
   - Un titre clair et descriptif
   - Une description détaillée du problème
   - Les étapes pour reproduire le bug
   - Le comportement attendu vs le comportement actuel
   - Informations sur l'environnement (OS, version Android, etc.)

### Proposer une Fonctionnalité

Pour proposer une nouvelle fonctionnalité :

1. Vérifiez qu'elle n'a pas déjà été proposée
2. Créez une issue avec :
   - Un titre clair
   - Une description détaillée de la fonctionnalité
   - Justification de pourquoi elle serait utile
   - Exemples d'utilisation si applicable

### Soumettre du Code

1. Fork le projet
2. Créez une branche pour votre fonctionnalité (`git checkout -b feature/ma-fonctionnalite`)
3. Committez vos changements (`git commit -m 'Ajout de ma fonctionnalité'`)
4. Push vers la branche (`git push origin feature/ma-fonctionnalite`)
5. Ouvrez une Pull Request

## 🔧 Processus de Développement

### Configuration de l'Environnement

1. Fork et clone le repository
2. Ouvrir dans Android Studio
3. Synchroniser Gradle
4. Vérifier que le projet compile sans erreurs

### Workflow Git

```
main (branche principale)
  └── feature/nom-fonctionnalite (votre branche)
```

**Règles** :
- Ne jamais commit directement sur `main`
- Créer une branche pour chaque fonctionnalité/correction
- Utiliser des noms de branches descriptifs

### Convention de Nommage des Branches

- `feature/nom-fonctionnalite` : Nouvelle fonctionnalité
- `fix/nom-bug` : Correction de bug
- `docs/nom-documentation` : Amélioration de la documentation
- `refactor/nom-refactorisation` : Refactorisation du code

## 📝 Standards de Code

### Style Java

- Suivre les conventions Java standard
- Utiliser des noms de variables et méthodes clairs et descriptifs
- Commenter le code complexe
- Utiliser JavaDoc pour les classes et méthodes publiques

### Formatage

- Indentation : 4 espaces (pas de tabs)
- Longueur de ligne : Maximum 100 caractères
- Accolades : Style K&R (accolade ouvrante sur la même ligne)

**Exemple** :
```java
public class MaClasse {
    private String nom;
    
    public MaClasse(String nom) {
        this.nom = nom;
    }
    
    public String getNom() {
        return nom;
    }
}
```

### Nommage

- **Classes** : PascalCase (`NoteAdapter`)
- **Méthodes** : camelCase (`getNom()`, `setupListeners()`)
- **Variables** : camelCase (`listeNotes`, `buttonAjouter`)
- **Constantes** : UPPER_SNAKE_CASE (`REQUEST_CODE_ADD_NOTE`)
- **Packages** : lowercase (`com.example.mynotes`)

### Commentaires

- Commenter le **pourquoi**, pas le **comment**
- Utiliser JavaDoc pour les classes et méthodes publiques
- Garder les commentaires à jour avec le code

**Exemple de JavaDoc** :
```java
/**
 * Crée et configure la vue pour chaque élément de la liste.
 * 
 * @param position La position de l'élément dans la liste
 * @param convertView La vue recyclée (si disponible)
 * @param parent Le parent de la vue
 * @return La vue configurée pour l'élément
 */
```

## 🧪 Tests

### Avant de Soumettre

- Vérifier que le code compile sans erreurs
- Tester manuellement toutes les fonctionnalités modifiées
- Vérifier qu'il n'y a pas de régressions

### Tests Recommandés

- Tests unitaires pour la logique métier
- Tests d'intégration pour les activités
- Tests UI avec Espresso (si applicable)

## 📚 Documentation

### Mettre à Jour la Documentation

Si vous ajoutez/modifiez du code :

1. **Mettre à jour les commentaires JavaDoc** si nécessaire
2. **Mettre à jour README.md** si vous ajoutez des fonctionnalités
3. **Mettre à jour DOCUMENTATION_API.md** si vous modifiez l'API
4. **Mettre à jour CHANGELOG.md** avec vos modifications

### Format de Commit

Utiliser des messages de commit clairs et descriptifs :

```
Format : <type>(<scope>) : <sujet>

<corps optionnel>

<footer optionnel>
```

**Types** :
- `feat` : Nouvelle fonctionnalité
- `fix` : Correction de bug
- `docs` : Documentation
- `style` : Formatage, pas de changement de code
- `refactor` : Refactorisation
- `test` : Ajout/modification de tests
- `chore` : Tâches de maintenance

**Exemples** :
```
feat(NoteAdapter) : Ajout du filtrage par priorité

fix(AddNoteActivity) : Correction de la validation de date

docs(README) : Mise à jour de la section installation
```

## 🔍 Vérifications Avant Soumission

Avant de soumettre une Pull Request, vérifier :

- [ ] Le code compile sans erreurs
- [ ] Le code suit les standards de style
- [ ] Les tests passent (si applicable)
- [ ] La documentation est à jour
- [ ] Le CHANGELOG.md est mis à jour
- [ ] Les commentaires sont clairs et pertinents
- [ ] Pas de code commenté ou inutilisé
- [ ] Pas de warnings majeurs

## 📤 Soumission de Modifications

### Pull Request

1. **Titre clair** : Décrit brièvement la modification
2. **Description détaillée** :
   - Ce qui a été modifié
   - Pourquoi cela a été modifié
   - Comment tester les modifications
3. **Référencer les issues** : Si applicable, référencer les issues liées
4. **Screenshots** : Si vous modifiez l'UI, inclure des screenshots

### Template de Pull Request

```markdown
## Description
Brève description des modifications

## Type de modification
- [ ] Bug fix
- [ ] Nouvelle fonctionnalité
- [ ] Refactorisation
- [ ] Documentation
- [ ] Autre

## Comment tester
1. Étape 1
2. Étape 2
3. ...

## Checklist
- [ ] Code compilé sans erreurs
- [ ] Tests passent
- [ ] Documentation mise à jour
- [ ] CHANGELOG.md mis à jour
```

## 🎯 Priorités de Développement

### Haute Priorité
- Corrections de bugs critiques
- Améliorations de sécurité
- Améliorations de performance

### Moyenne Priorité
- Nouvelles fonctionnalités demandées
- Améliorations de l'UI/UX
- Optimisations

### Basse Priorité
- Refactorisations
- Améliorations de documentation
- Nettoyage de code

## ❓ Questions

Si vous avez des questions :

1. Consulter la documentation existante
2. Chercher dans les issues existantes
3. Créer une nouvelle issue avec la question

## 🙏 Remerciements

Merci de prendre le temps de contribuer à MyNotes ! Chaque contribution, même petite, est appréciée.

---

**Note** : Ce guide est évolutif et peut être amélioré. N'hésitez pas à proposer des améliorations !

