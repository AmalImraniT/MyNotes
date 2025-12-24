package com.example.mynotes;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.example.myapplication.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Activité permettant d'ajouter une nouvelle note avec photo.
 * 
 * Cette activité contient un formulaire avec :
 * - Un champ pour le nom de la note
 * - Un champ pour la description
 * - Un champ pour la date
 * - Un spinner pour sélectionner la priorité
 * - Un bouton pour prendre une photo de l'étudiant
 * 
 * Lors de la validation, les données sont renvoyées à l'activité parente
 * et cette activité se termine automatiquement.
 * 
 * @author Développeur Android
 * @version 3.0
 */
public class AddNoteActivity extends AppCompatActivity {
    
    // Composants du formulaire
    private TextInputEditText editTextNom;
    private TextInputEditText editTextDescription;
    private TextInputEditText editTextDate;
    private Spinner spinnerPriorite;
    private MaterialButton buttonEnregistrer;
    private MaterialButton buttonPrendrePhoto;
    private ImageView imageViewPhoto;
    private Toolbar toolbar;
    
    // Options de priorité
    private String[] priorites = {"Basse", "Moyenne", "Haute"};
    
    // Gestion de la photo
    private String currentPhotoPath;
    private static final int REQUEST_CAMERA_PERMISSION = 100;
    
    // Launcher pour la caméra
    private ActivityResultLauncher<Uri> takePictureLauncher;
    
    /**
     * Méthode appelée à la création de l'activité
     * @param savedInstanceState État sauvegardé de l'activité
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        
        // Configuration de la toolbar
        setupToolbar();
        
        // Initialisation des composants
        initViews();
        
        // Configuration du launcher pour la caméra
        setupCameraLauncher();
        
        // Configuration du spinner de priorité
        setupSpinner();
        
        // Configuration des événements
        setupListeners();
    }
    
    /**
     * Configure la toolbar
     */
    private void setupToolbar() {
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }
    
    /**
     * Gère les clics sur les éléments de la toolbar
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    
    /**
     * Initialise les références aux vues XML
     */
    private void initViews() {
        editTextNom = findViewById(R.id.editTextNom);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextDate = findViewById(R.id.editTextDate);
        spinnerPriorite = findViewById(R.id.spinnerPriorite);
        buttonEnregistrer = findViewById(R.id.buttonEnregistrer);
        buttonPrendrePhoto = findViewById(R.id.buttonPrendrePhoto);
        imageViewPhoto = findViewById(R.id.imageViewPhoto);
    }
    
    /**
     * Configure le launcher pour la caméra
     */
    private void setupCameraLauncher() {
        takePictureLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicture(),
            new ActivityResultCallback<Boolean>() {
                @Override
                public void onActivityResult(Boolean success) {
                    if (success && currentPhotoPath != null) {
                        // Afficher la photo capturée
                        displayPhoto(currentPhotoPath);
                    } else {
                        Toast.makeText(AddNoteActivity.this, "Erreur lors de la capture de la photo", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        );
    }
    
    /**
     * Configure le spinner avec les options de priorité
     */
    private void setupSpinner() {
        // Création d'un adaptateur personnalisé pour le spinner avec meilleure lisibilité
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                priorites
        ) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView textView = (TextView) view;
                textView.setTextSize(18);
                textView.setTextColor(ContextCompat.getColor(AddNoteActivity.this, R.color.text_primary));
                textView.setPadding(12, 12, 12, 12);
                return view;
            }
            
            @Override
            public android.view.View getDropDownView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getDropDownView(position, convertView, parent);
                TextView textView = (TextView) view;
                textView.setTextSize(18);
                textView.setTextColor(ContextCompat.getColor(AddNoteActivity.this, R.color.text_primary));
                textView.setPadding(16, 16, 16, 16);
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriorite.setAdapter(adapter);
    }
    
    /**
     * Configure les écouteurs d'événements
     */
    private void setupListeners() {
        // Clic sur le bouton "Enregistrer"
        buttonEnregistrer.setOnClickListener(v -> {
            // Validation et enregistrement de la note
            enregistrerNote();
        });
        
        // Clic sur le bouton "Prendre une photo"
        buttonPrendrePhoto.setOnClickListener(v -> {
            prendrePhoto();
        });
    }
    
    /**
     * Vérifie les permissions et lance la caméra
     */
    private void prendrePhoto() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            // Demander la permission
            ActivityCompat.requestPermissions(this, 
                new String[]{Manifest.permission.CAMERA}, 
                REQUEST_CAMERA_PERMISSION);
            return;
        }
        
        // Créer un fichier pour la photo
        File photoFile = null;
        try {
            photoFile = createImageFile();
        } catch (IOException ex) {
            Toast.makeText(this, "Erreur lors de la création du fichier", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (photoFile != null) {
            Uri photoURI = FileProvider.getUriForFile(this,
                "com.example.myapplication.fileprovider",
                photoFile);
            
            takePictureLauncher.launch(photoURI);
        }
    }
    
    /**
     * Crée un fichier image avec un nom unique
     */
    private File createImageFile() throws IOException {
        // Créer un nom de fichier unique
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
            imageFileName,
            ".jpg",
            storageDir
        );
        
        // Sauvegarder le chemin pour l'utiliser plus tard
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    
    /**
     * Affiche la photo capturée dans l'ImageView
     */
    private void displayPhoto(String photoPath) {
        if (photoPath != null) {
            Bitmap bitmap = BitmapFactory.decodeFile(photoPath);
            if (bitmap != null) {
                imageViewPhoto.setImageBitmap(bitmap);
                imageViewPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
    }
    
    /**
     * Gère la réponse aux demandes de permissions
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                prendrePhoto();
            } else {
                Toast.makeText(this, "Permission caméra refusée", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    /**
     * Valide les données et enregistre la note
     */
    private void enregistrerNote() {
        // Récupération des valeurs saisies
        String nom = editTextNom.getText() != null ? editTextNom.getText().toString().trim() : "";
        String description = editTextDescription.getText() != null ? editTextDescription.getText().toString().trim() : "";
        String date = editTextDate.getText() != null ? editTextDate.getText().toString().trim() : "";
        String priorite = spinnerPriorite.getSelectedItem().toString();
        
        // Validation des champs obligatoires
        if (nom.isEmpty()) {
            Toast.makeText(this, "Veuillez saisir un nom", Toast.LENGTH_SHORT).show();
            editTextNom.requestFocus();
            return;
        }
        
        if (date.isEmpty()) {
            Toast.makeText(this, "Veuillez saisir une date", Toast.LENGTH_SHORT).show();
            editTextDate.requestFocus();
            return;
        }
        
        // Création de l'intent de retour avec les données
        Intent resultIntent = new Intent();
        resultIntent.putExtra("nom", nom);
        resultIntent.putExtra("description", description);
        resultIntent.putExtra("date", date);
        resultIntent.putExtra("priorite", priorite);
        resultIntent.putExtra("photoPath", currentPhotoPath);
        
        // Retour à l'activité parente avec succès
        setResult(RESULT_OK, resultIntent);
        
        // Fermeture de l'activité
        finish();
    }
}
