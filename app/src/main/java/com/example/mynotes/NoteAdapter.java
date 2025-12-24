package com.example.mynotes;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Adaptateur personnalisé pour afficher une liste de notes dans une ListView.
 * 
 * Cet adaptateur hérite de BaseAdapter et personnalise l'affichage de chaque
 * élément de la liste avec le nom, la description, la date et un badge de priorité.
 * 
 * @author Développeur Android
 * @version 2.0
 */
public class NoteAdapter extends BaseAdapter {
    
    // Liste des notes à afficher
    private List<Note> notes;
    
    // Contexte de l'application
    private Context context;
    
    // Inflater pour charger les layouts XML
    private LayoutInflater inflater;
    
    /**
     * Constructeur de l'adaptateur
     * 
     * @param context Le contexte de l'application
     * @param notes La liste des notes à afficher
     */
    public NoteAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes != null ? notes : new ArrayList<>();
        this.inflater = LayoutInflater.from(context);
    }
    
    /**
     * Retourne le nombre d'éléments dans la liste
     * @return Le nombre de notes
     */
    @Override
    public int getCount() {
        return notes.size();
    }
    
    /**
     * Récupère un élément à une position donnée
     * @param position La position de l'élément
     * @return L'objet Note à la position donnée
     */
    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }
    
    /**
     * Récupère l'ID d'un élément (non utilisé ici)
     * @param position La position de l'élément
     * @return L'ID de l'élément
     */
    @Override
    public long getItemId(int position) {
        return position;
    }
    
    /**
     * Crée et configure la vue pour chaque élément de la liste
     * 
     * @param position La position de l'élément dans la liste
     * @param convertView La vue recyclée (si disponible)
     * @param parent Le parent de la vue
     * @return La vue configurée pour l'élément
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        
        // Si la vue n'existe pas, on la crée
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_note, parent, false);
            holder = new ViewHolder();
            holder.textViewNom = convertView.findViewById(R.id.textViewNom);
            holder.textViewDescription = convertView.findViewById(R.id.textViewDescription);
            holder.textViewDate = convertView.findViewById(R.id.textViewDate);
            holder.textViewPrioriteBadge = convertView.findViewById(R.id.textViewPrioriteBadge);
            convertView.setTag(holder);
        } else {
            // Sinon, on récupère le holder existant
            holder = (ViewHolder) convertView.getTag();
        }
        
        // Récupération de la note à la position donnée
        Note note = notes.get(position);
        
        // Configuration de l'affichage
        holder.textViewNom.setText(note.getNom());
        holder.textViewDate.setText(note.getDate());
        
        // Affichage de la description si elle existe
        String description = note.getDescription();
        if (description != null && !description.trim().isEmpty()) {
            holder.textViewDescription.setText(description);
            holder.textViewDescription.setVisibility(View.VISIBLE);
        } else {
            holder.textViewDescription.setVisibility(View.GONE);
        }
        
        // Configuration du badge de priorité avec couleur
        String priorite = note.getPriorite();
        if (priorite != null) {
            holder.textViewPrioriteBadge.setText(priorite);
            holder.textViewPrioriteBadge.setVisibility(View.VISIBLE);
            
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
            GradientDrawable drawable = (GradientDrawable) holder.textViewPrioriteBadge.getBackground();
            if (drawable != null) {
                drawable.setColor(ContextCompat.getColor(context, colorRes));
            }
        } else {
            holder.textViewPrioriteBadge.setVisibility(View.GONE);
        }
        
        return convertView;
    }
    
    /**
     * Classe interne pour optimiser les performances (pattern ViewHolder)
     * Stocke les références aux vues pour éviter les appels répétés à findViewById
     */
    private static class ViewHolder {
        TextView textViewNom;
        TextView textViewDescription;
        TextView textViewDate;
        TextView textViewPrioriteBadge;
    }
    
    /**
     * Met à jour la liste des notes
     * @param newNotes La nouvelle liste de notes
     */
    public void updateNotes(List<Note> newNotes) {
        this.notes = newNotes != null ? newNotes : new ArrayList<>();
        notifyDataSetChanged();
    }
}
