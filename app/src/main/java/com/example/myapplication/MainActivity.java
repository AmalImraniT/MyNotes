package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.NoteListActivity;

/**
 * Activité de démarrage de l'application.
 * 
 * Cette activité redirige automatiquement vers NoteListActivity
 * qui est l'activité principale de l'application MyNotes.
 * 
 * Note: Cette activité peut être supprimée si MainActivity
 * n'est plus nécessaire dans le manifest.
 * 
 * @author Développeur Android
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Redirection vers l'activité principale MyNotes
        Intent intent = new Intent(this, NoteListActivity.class);
        startActivity(intent);
        finish(); // Ferme cette activité après la redirection
    }
}