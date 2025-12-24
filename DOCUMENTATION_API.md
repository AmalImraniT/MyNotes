# Documentation API - MyNotes

## 📚 Vue d'Ensemble

Ce document décrit l'API interne de l'application MyNotes, c'est-à-dire toutes les classes publiques, méthodes et propriétés disponibles pour le développement.

---

## 📦 Package : `com.example.mynotes`

### Classe : `Note`

Classe modèle représentant une note dans l'application.

#### Constructeurs

```java
public Note()
```
Constructeur par défaut créant une note vide.

```java
public Note(String nom, String description, String date, String priorite)
```
Constructeur avec paramètres.

**Paramètres** :
- `nom` (String) : Le nom de la note
- `description` (String) : La description de la note
- `date` (String) : La date de la note
- `priorite` (String) : La priorité ("Basse", "Moyenne" ou "Haute")

#### Méthodes Publiques

##### Getters

```java
public String getNom()
```
Retourne le nom de la note.

**Retour** : Le nom de la note (String)

---

```java
public String getDescription()
```
Retourne la description de la note.

**Retour** : La description de la note (String)

---

```java
public String getDate()
```
Retourne la date de la note.

**Retour** : La date de la note (String)

---

```java
public String getPriorite()
```
Retourne la priorité de la note.

**Retour** : La priorité ("Basse", "Moyenne" ou "Haute")

##### Setters

```java
public void setNom(String nom)
```
Définit le nom de la note.

**Paramètres** :
- `nom` (String) : Le nom à définir

---

```java
public void setDescription(String description)
```
Définit la description de la note.

**Paramètres** :
- `description` (String) : La description à définir

---

```java
public void setDate(String date)
```
Définit la date de la note.

**Paramètres** :
- `date` (String) : La date à définir

---

```java
public void setPriorite(String priorite)
```
Définit la priorité de la note.

**Paramètres** :
- `priorite` (String) : La priorité ("Basse", "Moyenne" ou "Haute")

##### Autres Méthodes

```java
public String toString()
```
Retourne une représentation textuelle de la note.

**Retour** : String au format "Note{nom='...', description='...', date='...', priorite='...'}"

---

### Classe : `NoteAdapter`

Adaptateur personnalisé pour afficher une liste de notes dans une ListView.

#### Constructeurs

```java
public NoteAdapter(Context context, List<Note> notes)
```
Crée un nouvel adaptateur.

**Paramètres** :
- `context` (Context) : Le contexte de l'application
- `notes` (List<Note>) : La liste des notes à afficher (peut être null)

#### Méthodes Publiques

##### Méthodes de BaseAdapter

```java
public int getCount()
```
Retourne le nombre d'éléments dans la liste.

**Retour** : Le nombre de notes (int)

---

```java
public Object getItem(int position)
```
Récupère un élément à une position donnée.

**Paramètres** :
- `position` (int) : La position de l'élément (0-indexed)

**Retour** : L'objet Note à la position donnée

---

```java
public long getItemId(int position)
```
Récupère l'ID d'un élément.

**Paramètres** :
- `position` (int) : La position de l'élément

**Retour** : L'ID de l'élément (ici, la position)

---

```java
public View getView(int position, View convertView, ViewGroup parent)
```
Crée et configure la vue pour chaque élément de la liste.

**Paramètres** :
- `position` (int) : La position de l'élément
- `convertView` (View) : La vue recyclée (peut être null)
- `parent` (ViewGroup) : Le parent de la vue

**Retour** : La vue configurée pour l'élément

**Comportement** :
- Utilise le pattern ViewHolder pour optimiser les performances
- Applique une couleur de fond selon la priorité :
  - "Basse" → Vert clair (#E8F5E9)
  - "Moyenne" → Jaune clair (#FFF9C4)
  - "Haute" → Rouge clair (#FFEBEE)

##### Méthodes Personnalisées

```java
public void updateNotes(List<Note> newNotes)
```
Met à jour la liste des notes et notifie l'adaptateur du changement.

**Paramètres** :
- `newNotes` (List<Note>) : La nouvelle liste de notes (peut être null)

**Effets** : Appelle automatiquement `notifyDataSetChanged()`

---

### Classe : `NoteListActivity`

Activité principale affichant la liste de toutes les notes.

#### Constantes

```java
private static final int REQUEST_CODE_ADD_NOTE = 1
```
Code de requête pour l'ajout d'une note.

#### Méthodes Protégées

##### Cycle de Vie

```java
protected void onCreate(Bundle savedInstanceState)
```
Méthode appelée à la création de l'activité.

**Paramètres** :
- `savedInstanceState` (Bundle) : État sauvegardé de l'activité

**Actions** :
- Initialise les vues
- Crée la liste des notes
- Configure l'adaptateur
- Configure les écouteurs d'événements

---

```java
protected void onActivityResult(int requestCode, int resultCode, Intent data)
```
Méthode appelée lorsqu'une activité enfant retourne un résultat.

**Paramètres** :
- `requestCode` (int) : Le code de requête
- `resultCode` (int) : Le code de résultat (RESULT_OK, RESULT_CANCELED)
- `data` (Intent) : Les données retournées

**Comportement** :
- Si `requestCode == REQUEST_CODE_ADD_NOTE` et `resultCode == RESULT_OK` :
  - Récupère les données de la nouvelle note
  - Crée un objet Note
  - Ajoute la note à la liste
  - Met à jour l'adaptateur

#### Méthodes Privées

```java
private void initViews()
```
Initialise les références aux vues XML.

**Vues initialisées** :
- `listViewNotes` : La ListView affichant les notes
- `buttonAjouter` : Le bouton pour ajouter une note

---

```java
private void setupListeners()
```
Configure les écouteurs d'événements.

**Événements configurés** :
- Clic sur `buttonAjouter` → Ouvre `AddNoteActivity`
- Clic sur un élément de `listViewNotes` → Ouvre `DetailsNoteActivity` avec les données de la note

---

### Classe : `AddNoteActivity`

Activité permettant d'ajouter une nouvelle note.

#### Constantes

```java
private String[] priorites = {"Basse", "Moyenne", "Haute"}
```
Tableau des options de priorité disponibles.

#### Méthodes Protégées

##### Cycle de Vie

```java
protected void onCreate(Bundle savedInstanceState)
```
Méthode appelée à la création de l'activité.

**Actions** :
- Initialise les vues
- Configure le spinner de priorité
- Configure les écouteurs d'événements

#### Méthodes Privées

```java
private void initViews()
```
Initialise les références aux vues XML.

**Vues initialisées** :
- `editTextNom` : Champ de saisie du nom
- `editTextDescription` : Champ de saisie de la description
- `editTextDate` : Champ de saisie de la date
- `spinnerPriorite` : Spinner de sélection de priorité
- `buttonEnregistrer` : Bouton d'enregistrement

---

```java
private void setupSpinner()
```
Configure le spinner avec les options de priorité.

**Actions** :
- Crée un ArrayAdapter avec les options de priorité
- Attache l'adaptateur au spinner

---

```java
private void setupListeners()
```
Configure les écouteurs d'événements.

**Événements configurés** :
- Clic sur `buttonEnregistrer` → Appelle `enregistrerNote()`

---

```java
private void enregistrerNote()
```
Valide les données et enregistre la note.

**Validation** :
- Vérifie que le nom n'est pas vide
- Vérifie que la date n'est pas vide
- Affiche un Toast en cas d'erreur

**Actions en cas de succès** :
- Crée un Intent avec les données de la note
- Appelle `setResult(RESULT_OK, intent)`
- Appelle `finish()` pour fermer l'activité

**Clés Intent utilisées** :
- "nom" : Le nom de la note
- "description" : La description de la note
- "date" : La date de la note
- "priorite" : La priorité de la note

---

### Classe : `DetailsNoteActivity`

Activité affichant les détails complets d'une note.

#### Méthodes Protégées

##### Cycle de Vie

```java
protected void onCreate(Bundle savedInstanceState)
```
Méthode appelée à la création de l'activité.

**Actions** :
- Initialise les vues
- Affiche les détails de la note

#### Méthodes Privées

```java
private void initViews()
```
Initialise les références aux vues XML.

**Vues initialisées** :
- `textViewNom` : Affichage du nom
- `textViewDescription` : Affichage de la description
- `textViewDate` : Affichage de la date
- `textViewPriorite` : Affichage de la priorité

---

```java
private void afficherDetails()
```
Récupère les données de l'Intent et les affiche.

**Clés Intent utilisées** :
- "nom" : Le nom de la note
- "description" : La description de la note
- "date" : La date de la note
- "priorite" : La priorité de la note

**Comportement** :
- Récupère les valeurs via `getIntent().getStringExtra()`
- Affiche les valeurs dans les TextView correspondants
- Si la description est vide, affiche "Aucune description"

---

## 🔑 Clés Intent

### Clés utilisées pour transmettre les données

| Clé | Type | Description | Utilisée dans |
|-----|------|-------------|---------------|
| "nom" | String | Le nom de la note | AddNoteActivity → NoteListActivity<br>NoteListActivity → DetailsNoteActivity |
| "description" | String | La description de la note | AddNoteActivity → NoteListActivity<br>NoteListActivity → DetailsNoteActivity |
| "date" | String | La date de la note | AddNoteActivity → NoteListActivity<br>NoteListActivity → DetailsNoteActivity |
| "priorite" | String | La priorité de la note | AddNoteActivity → NoteListActivity<br>NoteListActivity → DetailsNoteActivity |

---

## 🎨 Ressources XML

### Layouts

| Layout | ID | Description |
|--------|----|----|
| `activity_note_list.xml` | - | Layout principal avec ListView |
| `activity_add_note.xml` | - | Layout du formulaire d'ajout |
| `activity_details_note.xml` | - | Layout d'affichage des détails |
| `item_note.xml` | - | Layout d'un élément de liste |

### IDs des Composants

#### activity_note_list.xml
- `listViewNotes` : ListView affichant les notes
- `buttonAjouter` : Bouton pour ajouter une note

#### activity_add_note.xml
- `editTextNom` : Champ de saisie du nom
- `editTextDescription` : Champ de saisie de la description
- `editTextDate` : Champ de saisie de la date
- `spinnerPriorite` : Spinner de sélection de priorité
- `buttonEnregistrer` : Bouton d'enregistrement

#### activity_details_note.xml
- `textViewNom` : Affichage du nom
- `textViewDescription` : Affichage de la description
- `textViewDate` : Affichage de la date
- `textViewPriorite` : Affichage de la priorité

#### item_note.xml
- `textViewNom` : Affichage du nom dans la liste
- `textViewDate` : Affichage de la date dans la liste

---

## 📝 Exemples d'Utilisation

### Créer une Note

```java
Note note = new Note("Ma Note", "Description", "01/01/2024", "Haute");
```

### Utiliser l'Adaptateur

```java
List<Note> notes = new ArrayList<>();
notes.add(new Note("Note 1", "Desc 1", "01/01/2024", "Basse"));
notes.add(new Note("Note 2", "Desc 2", "02/01/2024", "Haute"));

NoteAdapter adapter = new NoteAdapter(context, notes);
listView.setAdapter(adapter);
```

### Mettre à Jour l'Adaptateur

```java
List<Note> nouvellesNotes = filtrerNotes(listeOriginale);
adapter.updateNotes(nouvellesNotes);
```

### Naviguer vers AddNoteActivity

```java
Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
startActivityForResult(intent, REQUEST_CODE_ADD_NOTE);
```

### Récupérer les Données d'une Note

```java
Intent intent = getIntent();
String nom = intent.getStringExtra("nom");
String description = intent.getStringExtra("description");
String date = intent.getStringExtra("date");
String priorite = intent.getStringExtra("priorite");
```

---

## ⚠️ Notes Importantes

1. **Thread Safety** : Les méthodes de l'adaptateur ne sont pas thread-safe. Appeler depuis le thread UI uniquement.

2. **Performance** : L'adaptateur utilise le pattern ViewHolder pour optimiser les performances. Ne pas modifier ce comportement sans raison.

3. **Validation** : Toujours valider les données avant de créer un objet Note.

4. **Intents** : Vérifier que les clés Intent correspondent exactement (sensible à la casse).

---

**Version** : 1.0  
**Dernière mise à jour** : 2024

