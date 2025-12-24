# Guide de Développement - MyNotes

## 🚀 Démarrage Rapide

### Prérequis
- Android Studio Hedgehog ou version ultérieure
- JDK 11 ou supérieur
- SDK Android (API 24 minimum)
- Git (optionnel)

### Installation

1. **Cloner le projet**
   ```bash
   git clone [URL_DU_REPO]
   cd MyApplication
   ```

2. **Ouvrir dans Android Studio**
   - File → Open → Sélectionner le dossier `MyApplication`
   - Attendre la synchronisation Gradle

3. **Configurer l'émulateur**
   - Tools → Device Manager → Create Device
   - Choisir un appareil (ex: Pixel 5)
   - Sélectionner une image système (API 24+)

4. **Lancer l'application**
   - Cliquer sur le bouton Run (▶️) ou `Shift + F10`
   - Sélectionner l'émulateur ou un appareil connecté

## 📁 Structure du Projet

```
MyApplication/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mynotes/
│   │   │   │   ├── Note.java
│   │   │   │   ├── NoteAdapter.java
│   │   │   │   ├── NoteListActivity.java
│   │   │   │   ├── AddNoteActivity.java
│   │   │   │   └── DetailsNoteActivity.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_note_list.xml
│   │   │   │   │   ├── activity_add_note.xml
│   │   │   │   │   ├── activity_details_note.xml
│   │   │   │   │   └── item_note.xml
│   │   │   │   ├── values/
│   │   │   │   │   └── strings.xml
│   │   │   │   └── ...
│   │   │   └── AndroidManifest.xml
│   │   └── test/          # Tests unitaires
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## 🛠️ Configuration du Projet

### build.gradle (Module app)

```gradle
android {
    namespace 'com.example.myapplication'
    compileSdk 36
    
    defaultConfig {
        applicationId "com.example.myapplication"
        minSdk 24
        targetSdk 36
        versionCode 1
        versionName "1.0"
    }
    
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_11
        targetCompatibility JavaVersion.VERSION_11
    }
}
```

### Dépendances Principales

- `androidx.appcompat:appcompat` : Support des activités
- `com.google.android.material:material` : Composants Material Design
- `androidx.activity:activity` : Gestion des activités

## 💻 Développement

### Ajouter une Nouvelle Fonctionnalité

#### Exemple : Ajouter un Filtre par Priorité

1. **Modifier NoteListActivity.java**
   ```java
   // Ajouter un Spinner pour le filtre
   private Spinner spinnerFiltre;
   
   // Dans onCreate()
   spinnerFiltre = findViewById(R.id.spinnerFiltre);
   setupFiltre();
   
   // Nouvelle méthode
   private void setupFiltre() {
       spinnerFiltre.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
           @Override
           public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
               filtrerNotes(position);
           }
           // ...
       });
   }
   
   private void filtrerNotes(int position) {
       List<Note> notesFiltrees = new ArrayList<>();
       String prioriteFiltre = priorites[position];
       
       for (Note note : listeNotes) {
           if (prioriteFiltre.equals("Toutes") || note.getPriorite().equals(prioriteFiltre)) {
               notesFiltrees.add(note);
           }
       }
       
       adapter.updateNotes(notesFiltrees);
   }
   ```

2. **Modifier activity_note_list.xml**
   ```xml
   <Spinner
       android:id="@+id/spinnerFiltre"
       android:layout_width="match_parent"
       android:layout_height="wrap_content"
       android:layout_marginBottom="16dp" />
   ```

3. **Tester**
   - Lancer l'application
   - Vérifier le comportement du filtre

### Modifier l'Apparence

#### Changer les Couleurs de Priorité

Dans `NoteAdapter.java`, modifier la méthode `getView()` :

```java
switch (priorite) {
    case "Basse":
        convertView.setBackgroundColor(Color.parseColor("#VOTRE_COULEUR"));
        break;
    // ...
}
```

#### Modifier les Layouts

Les layouts XML sont dans `app/src/main/res/layout/`. Modifier directement les fichiers XML.

### Ajouter une Validation Personnalisée

Dans `AddNoteActivity.java`, modifier `enregistrerNote()` :

```java
private void enregistrerNote() {
    String nom = editTextNom.getText().toString().trim();
    
    // Validation personnalisée
    if (nom.length() < 3) {
        Toast.makeText(this, "Le nom doit contenir au moins 3 caractères", 
                      Toast.LENGTH_SHORT).show();
        return;
    }
    
    // Validation de la date (format)
    String date = editTextDate.getText().toString().trim();
    if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
        Toast.makeText(this, "Format de date invalide (JJ/MM/AAAA)", 
                      Toast.LENGTH_SHORT).show();
        return;
    }
    
    // ... reste du code
}
```

## 🧪 Tests

### Tests Unitaires

Créer un fichier `NoteTest.java` dans `app/src/test/java/` :

```java
import org.junit.Test;
import static org.junit.Assert.*;

public class NoteTest {
    
    @Test
    public void testNoteCreation() {
        Note note = new Note("Test", "Description", "01/01/2024", "Haute");
        assertEquals("Test", note.getNom());
        assertEquals("Haute", note.getPriorite());
    }
    
    @Test
    public void testNoteSetters() {
        Note note = new Note();
        note.setNom("Nouveau nom");
        assertEquals("Nouveau nom", note.getNom());
    }
}
```

Exécuter : Clic droit sur la classe → Run 'NoteTest'

### Tests d'Intégration

Utiliser Espresso pour tester l'interface :

```java
@RunWith(AndroidJUnit4.class)
public class NoteListActivityTest {
    
    @Rule
    public ActivityScenarioRule<NoteListActivity> activityRule =
            new ActivityScenarioRule<>(NoteListActivity.class);
    
    @Test
    public void testAddButton() {
        onView(withId(R.id.buttonAjouter))
            .perform(click());
        
        onView(withId(R.id.editTextNom))
            .check(matches(isDisplayed()));
    }
}
```

## 🐛 Débogage

### Utiliser Logcat

```java
import android.util.Log;

// Dans votre code
Log.d("MyNotes", "Nom de la note : " + note.getNom());
Log.e("MyNotes", "Erreur : " + exception.getMessage());
```

Filtrer dans Logcat : Tag = "MyNotes"

### Points d'Arrêt (Breakpoints)

1. Cliquer dans la marge gauche à côté du numéro de ligne
2. Lancer en mode Debug (🐛)
3. L'application s'arrêtera au point d'arrêt
4. Inspecter les variables dans le panneau Debug

### Vérifier les Intents

```java
// Dans DetailsNoteActivity
Intent intent = getIntent();
Log.d("MyNotes", "Intent extras : " + intent.getExtras().toString());
```

## 📦 Build et Distribution

### Générer un APK de Débogage

```bash
./gradlew assembleDebug
```

L'APK sera dans : `app/build/outputs/apk/debug/app-debug.apk`

### Générer un APK de Release

1. **Configurer la signature** dans `build.gradle` :
   ```gradle
   signingConfigs {
       release {
           storeFile file("keystore.jks")
           storePassword "password"
           keyAlias "key"
           keyPassword "password"
       }
   }
   ```

2. **Build** :
   ```bash
   ./gradlew assembleRelease
   ```

### Générer un AAB (Android App Bundle)

```bash
./gradlew bundleRelease
```

## 🔧 Outils Utiles

### Android Studio

- **Layout Editor** : Éditeur visuel pour les layouts XML
- **Profiler** : Analyse des performances
- **Lint** : Détection des problèmes de code
- **Refactor** : Renommage et restructuration

### Commandes Gradle Utiles

```bash
# Nettoyer le projet
./gradlew clean

# Build complet
./gradlew build

# Exécuter les tests
./gradlew test

# Vérifier le code (Lint)
./gradlew lint
```

## 📚 Ressources

### Documentation Officielle
- [Android Developers](https://developer.android.com)
- [Material Design](https://material.io/design)
- [Java Documentation](https://docs.oracle.com/javase/11/docs/api/)

### Concepts Clés
- **Activities** : [Guide Android](https://developer.android.com/guide/components/activities)
- **Intents** : [Guide Android](https://developer.android.com/guide/components/intents-filters)
- **ListView** : [Guide Android](https://developer.android.com/reference/android/widget/ListView)
- **BaseAdapter** : [Documentation](https://developer.android.com/reference/android/widget/BaseAdapter)

## ⚠️ Problèmes Courants

### Erreur : "Cannot resolve symbol R"
**Solution** : File → Invalidate Caches / Restart

### Erreur : "Package does not exist"
**Solution** : Vérifier les imports et synchroniser Gradle

### L'application ne se lance pas
**Solution** : 
- Vérifier AndroidManifest.xml
- Vérifier que l'activité principale est déclarée
- Vérifier les logs dans Logcat

### Les données ne s'affichent pas
**Solution** :
- Vérifier que `notifyDataSetChanged()` est appelé
- Vérifier que l'adaptateur est bien attaché à la ListView
- Vérifier les données dans le Logcat

## 🎓 Bonnes Pratiques

1. **Nommage** : Utiliser des noms clairs et explicites
2. **Commentaires** : Documenter le code complexe
3. **Structure** : Organiser le code en méthodes logiques
4. **Validation** : Toujours valider les entrées utilisateur
5. **Gestion d'erreurs** : Gérer les cas d'erreur
6. **Performance** : Utiliser ViewHolder pour les listes
7. **Tests** : Écrire des tests pour les fonctionnalités critiques

---

**Conseil** : Commencez par comprendre le code existant avant d'ajouter de nouvelles fonctionnalités. Le code est bien commenté pour faciliter la compréhension.

