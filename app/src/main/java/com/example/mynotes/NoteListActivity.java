package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.myapplication.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Home Page / Dashboard principal de l'application My Notes.
 * 
 * Cette activité affiche :
 * - Un header de bienvenue personnalisé
 * - Des statistiques en temps réel (nombre total de notes, notes prioritaires)
 * - La liste complète des notes avec un design moderne
 * - Un Navigation Drawer (Sidebar) pour accéder rapidement à toutes les notes
 * 
 * Fonctionnalités :
 * - Visualiser toutes les notes dans une ListView avec un design moderne
 * - Ajouter une nouvelle note via un FloatingActionButton
 * - Consulter les détails d'une note en cliquant dessus
 * - Voir toutes les notes dans un Navigation Drawer (Sidebar)
 * 
 * Les notes sont affichées avec leur nom, description, date et un badge de priorité.
 * 
 * @author Développeur Android
 * @version 4.0
 */
public class NoteListActivity extends AppCompatActivity {
    
    // Composants de l'interface principale
    private ListView listViewNotes;
    private FloatingActionButton buttonAjouter;
    private TextView textViewCount;
    private TextView textViewEmpty;
    private TextView textViewTotalNotes;
    private TextView textViewHighPriority;
    private TextView textViewWelcomeMessage;
    private View cardEmpty;
    
    // Composants du Drawer
    private DrawerLayout drawerLayout;
    private ListView listViewNotesDrawer;
    private TextView textViewDrawerCount;
    private Toolbar toolbar;
    
    // Adaptateurs
    private NoteAdapter adapter;
    private NoteDrawerAdapter drawerAdapter;
    
    // Liste des notes (en mémoire pour cet exemple)
    // Dans une vraie application, on utiliserait une base de données
    private List<Note> listeNotes;
    
    // Launcher pour l'activité d'ajout de note
    private ActivityResultLauncher<Intent> addNoteLauncher;
    
    /**
     * Méthode appelée à la création de l'activité
     * @param savedInstanceState État sauvegardé de l'activité
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);
        
        // Initialisation des composants
        initViews();
        
        // Configuration de la toolbar et du drawer
        setupToolbar();
        setupDrawer();
        
        // Initialisation de la liste des notes
        listeNotes = new ArrayList<>();
        
        // Création des adaptateurs
        adapter = new NoteAdapter(this, listeNotes);
        listViewNotes.setAdapter(adapter);
        
        drawerAdapter = new NoteDrawerAdapter(this, listeNotes);
        listViewNotesDrawer.setAdapter(drawerAdapter);
        
        // Configuration du launcher pour l'activité d'ajout
        setupAddNoteLauncher();
        
        // Configuration des événements
        setupListeners();
        
        // Mise à jour de l'affichage
        updateUI();
    }
    
    /**
     * Initialise les références aux vues XML
     */
    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        listViewNotes = findViewById(R.id.listViewNotes);
        buttonAjouter = findViewById(R.id.buttonAjouter);
        textViewCount = findViewById(R.id.textViewCount);
        textViewEmpty = findViewById(R.id.textViewEmpty);
        textViewTotalNotes = findViewById(R.id.textViewTotalNotes);
        textViewHighPriority = findViewById(R.id.textViewHighPriority);
        textViewWelcomeMessage = findViewById(R.id.textViewWelcomeMessage);
        cardEmpty = findViewById(R.id.cardEmpty);
        drawerLayout = findViewById(R.id.drawer_layout);
        listViewNotesDrawer = findViewById(R.id.listViewNotesDrawer);
        textViewDrawerCount = findViewById(R.id.textViewDrawerCount);
    }
    
    /**
     * Configure la toolbar
     */
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(android.R.drawable.ic_menu_sort_by_size);
        }
    }
    
    /**
     * Configure le Navigation Drawer
     */
    private void setupDrawer() {
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        
        // Gestion du clic sur le bouton de la toolbar
        toolbar.setNavigationOnClickListener(v -> {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
    }
    
    /**
     * Configure le launcher pour l'activité d'ajout de note
     */
    private void setupAddNoteLauncher() {
        addNoteLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        // Récupération des données de la nouvelle note
                        String nom = data.getStringExtra("nom");
                        String description = data.getStringExtra("description");
                        String date = data.getStringExtra("date");
                        String priorite = data.getStringExtra("priorite");
                        String photoPath = data.getStringExtra("photoPath");
                        
                        // Création et ajout de la note à la liste
                        Note nouvelleNote = new Note(nom, description, date, priorite, photoPath);
                        listeNotes.add(nouvelleNote);
                        
                        // Mise à jour des adaptateurs pour rafraîchir l'affichage
                        adapter.notifyDataSetChanged();
                        drawerAdapter.notifyDataSetChanged();
                        
                        // Mise à jour de l'UI
                        updateUI();
                    }
                }
            }
        );
    }
    
    /**
     * Configure les écouteurs d'événements
     */
    private void setupListeners() {
        // Clic sur le bouton "Ajouter"
        buttonAjouter.setOnClickListener(v -> {
                // Ouverture de l'activité d'ajout
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
            addNoteLauncher.launch(intent);
        });
        
        // Clic sur un élément de la liste principale
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ouvrirDetailsNote(position);
            }
        });
        
        // Clic sur un élément de la liste du drawer
        listViewNotesDrawer.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Fermer le drawer
                drawerLayout.closeDrawer(GravityCompat.START);
                // Ouvrir les détails de la note
                ouvrirDetailsNote(position);
            }
        });
    }
    
    /**
     * Ouvre l'activité de détails pour une note
     * @param position La position de la note dans la liste
     */
    private void ouvrirDetailsNote(int position) {
                Note note = listeNotes.get(position);
                
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);
                intent.putExtra("nom", note.getNom());
                intent.putExtra("description", note.getDescription());
                intent.putExtra("date", note.getDate());
                intent.putExtra("priorite", note.getPriorite());
                intent.putExtra("photoPath", note.getPhotoPath());
                
                startActivity(intent);
    }
    
    /**
     * Met à jour l'interface utilisateur (compteur et message vide)
     */
    private void updateUI() {
        int count = listeNotes.size();
        
        // Calcul des statistiques
        int highPriorityCount = 0;
        for (Note note : listeNotes) {
            if ("Haute".equals(note.getPriorite())) {
                highPriorityCount++;
            }
        }
        
        // Mise à jour du compteur total dans les statistiques
        if (textViewTotalNotes != null) {
            textViewTotalNotes.setText(String.valueOf(count));
        }
        
        // Mise à jour du compteur de notes prioritaires
        if (textViewHighPriority != null) {
            textViewHighPriority.setText(String.valueOf(highPriorityCount));
        }
        
        // Mise à jour du message de bienvenue
        if (textViewWelcomeMessage != null) {
            if (count == 0) {
                textViewWelcomeMessage.setText("Commencez à créer vos notes");
            } else if (count == 1) {
                textViewWelcomeMessage.setText("Vous avez 1 note");
            } else {
                textViewWelcomeMessage.setText("Vous avez " + count + " notes");
            }
        }
        
        // Mise à jour du compteur dans la section "Mes Notes"
        if (textViewCount != null) {
            String countText = count == 1 ? "1 note" : count + " notes";
            textViewCount.setText(countText);
        }
        
        // Mise à jour du compteur dans le drawer
        if (textViewDrawerCount != null) {
            String countText = count == 1 ? "1 note" : count + " notes";
            textViewDrawerCount.setText(countText);
        }
        
        // Affichage/masquage du message vide
        if (count == 0) {
            if (cardEmpty != null) {
                cardEmpty.setVisibility(View.VISIBLE);
            }
            if (listViewNotes != null) {
                listViewNotes.setVisibility(View.GONE);
            }
        } else {
            if (cardEmpty != null) {
                cardEmpty.setVisibility(View.GONE);
            }
            if (listViewNotes != null) {
                listViewNotes.setVisibility(View.VISIBLE);
            }
        }
    }
    
    /**
     * Gère le bouton retour pour fermer le drawer s'il est ouvert
     */
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
    
}
