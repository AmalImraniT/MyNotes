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
 * Adaptateur pour afficher les notes dans le Navigation Drawer (Sidebar).
 * 
 * Version compacte de NoteAdapter optimisée pour l'affichage dans le drawer.
 * 
 * @author Développeur Android
 * @version 1.0
 */
public class NoteDrawerAdapter extends BaseAdapter {
    
    private List<Note> notes;
    private Context context;
    private LayoutInflater inflater;
    
    public NoteDrawerAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes != null ? notes : new ArrayList<>();
        this.inflater = LayoutInflater.from(context);
    }
    
    @Override
    public int getCount() {
        return notes.size();
    }
    
    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return position;
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_note_drawer, parent, false);
            holder = new ViewHolder();
            holder.textViewNom = convertView.findViewById(R.id.textViewNomDrawer);
            holder.textViewDate = convertView.findViewById(R.id.textViewDateDrawer);
            holder.textViewDescription = convertView.findViewById(R.id.textViewDescriptionDrawer);
            holder.textViewPrioriteBadge = convertView.findViewById(R.id.textViewPrioriteBadgeDrawer);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        
        Note note = notes.get(position);
        
        holder.textViewNom.setText(note.getNom());
        holder.textViewDate.setText(note.getDate());
        
        // Affichage de la description si disponible
        String description = note.getDescription();
        if (description != null && !description.trim().isEmpty()) {
            holder.textViewDescription.setText(description);
            holder.textViewDescription.setVisibility(View.VISIBLE);
        } else {
            holder.textViewDescription.setVisibility(View.GONE);
        }
        
        // Configuration du badge de priorité
        String priorite = note.getPriorite();
        if (priorite != null) {
            holder.textViewPrioriteBadge.setText(priorite);
            holder.textViewPrioriteBadge.setVisibility(View.VISIBLE);
            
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
            
            GradientDrawable drawable = (GradientDrawable) holder.textViewPrioriteBadge.getBackground();
            if (drawable != null) {
                drawable.setColor(ContextCompat.getColor(context, colorRes));
            }
        } else {
            holder.textViewPrioriteBadge.setVisibility(View.GONE);
        }
        
        return convertView;
    }
    
    private static class ViewHolder {
        TextView textViewNom;
        TextView textViewDate;
        TextView textViewDescription;
        TextView textViewPrioriteBadge;
    }
    
    public void updateNotes(List<Note> newNotes) {
        this.notes = newNotes != null ? newNotes : new ArrayList<>();
        notifyDataSetChanged();
    }
}

