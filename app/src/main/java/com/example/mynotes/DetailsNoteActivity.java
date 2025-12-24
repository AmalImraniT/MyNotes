package com.example.mynotes;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import com.example.myapplication.R;

/**
 * Activité affichant les détails complets d'une note.
 * 
 * Cette activité reçoit les données d'une note via un Intent
 * et les affiche de manière détaillée à l'utilisateur avec un design moderne.
 * 
 * Les données sont passées via Intent.putExtra() depuis NoteListActivity.
 * 
 * @author Développeur Android
 * @version 2.0
 */
public class DetailsNoteActivity extends AppCompatActivity {
    
    // Composants d'affichage
    private TextView textViewNom;
    private TextView textViewDescription;
    private TextView textViewDate;
    private TextView textViewPriorite;
    private ImageView imageViewPhoto;
    private Toolbar toolbar;
    
    /**
     * Méthode appelée à la création de l'activité
     * @param savedInstanceState État sauvegardé de l'activité
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);
        
        // Configuration de la toolbar
        setupToolbar();
        
        // Initialisation des composants
        initViews();
        
        // Récupération et affichage des données
        afficherDetails();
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
        textViewNom = findViewById(R.id.textViewNom);
        textViewDescription = findViewById(R.id.textViewDescription);
        textViewDate = findViewById(R.id.textViewDate);
        textViewPriorite = findViewById(R.id.textViewPriorite);
        imageViewPhoto = findViewById(R.id.imageViewPhoto);
    }
    
    /**
     * Récupère les données de l'Intent et les affiche
     */
    private void afficherDetails() {
        // Récupération de l'Intent qui a lancé cette activité
        android.content.Intent intent = getIntent();
        
        if (intent != null) {
            // Récupération des données via getStringExtra()
            String nom = intent.getStringExtra("nom");
            String description = intent.getStringExtra("description");
            String date = intent.getStringExtra("date");
            String priorite = intent.getStringExtra("priorite");
            String photoPath = intent.getStringExtra("photoPath");
            
            // Affichage de la photo si disponible
            if (photoPath != null && !photoPath.isEmpty()) {
                displayPhoto(photoPath);
            }
            
            // Affichage des données dans les TextView
            if (nom != null) {
                textViewNom.setText(nom);
            }
            
            if (description != null && !description.trim().isEmpty()) {
                textViewDescription.setText(description);
            } else {
                textViewDescription.setText("Aucune description disponible");
            }
            
            if (date != null) {
                textViewDate.setText(date);
            }
            
            // Configuration du badge de priorité avec couleur
            if (priorite != null) {
                textViewPriorite.setText(priorite);
                
                // Application de la couleur selon la priorité
                int colorRes;
                switch (priorite) {
                    case "Basse":
                        colorRes = R.color.priority_low;
                        break;
                    case "Moyenne":
                        colorRes = R.color.priority_medium;
                        break;
                    case "Haute":
                        colorRes = R.color.priority_high;
                        break;
                    default:
                        colorRes = R.color.priority_medium;
                        break;
                }
                
                // Application de la couleur au badge
                GradientDrawable drawable = (GradientDrawable) textViewPriorite.getBackground();
                if (drawable != null) {
                    drawable.setColor(ContextCompat.getColor(this, colorRes));
                }
            }
        }
    }
    
    /**
     * Affiche la photo de l'étudiant
     * @param photoPath Le chemin vers la photo
     */
    private void displayPhoto(String photoPath) {
        if (photoPath != null && !photoPath.isEmpty() && imageViewPhoto != null) {
            try {
                Bitmap bitmap = BitmapFactory.decodeFile(photoPath);
                if (bitmap != null) {
                    imageViewPhoto.setImageBitmap(bitmap);
                    imageViewPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageViewPhoto.setVisibility(android.view.View.VISIBLE);
                }
            } catch (Exception e) {
                // Erreur lors du chargement de la photo
                imageViewPhoto.setVisibility(android.view.View.GONE);
            }
        }
    }
}
