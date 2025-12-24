package com.example.mynotes;

/**
 * Classe modèle représentant une note dans l'application MyNotes.
 * 
 * Cette classe contient toutes les informations nécessaires pour représenter
 * une note : nom, description, date et priorité.
 * 
 * @author Développeur Android
 * @version 1.0
 */
public class Note {
    
    // Attributs de la note
    private String nom;
    private String description;
    private String date;
    private String priorite; // "Basse", "Moyenne" ou "Haute"
    private String photoPath; // Chemin vers la photo de l'étudiant
    
    /**
     * Constructeur par défaut
     */
    public Note() {
    }
    
    /**
     * Constructeur avec paramètres
     * 
     * @param nom Le nom de la note
     * @param description La description de la note
     * @param date La date de la note
     * @param priorite La priorité de la note (Basse, Moyenne, Haute)
     */
    public Note(String nom, String description, String date, String priorite) {
        this.nom = nom;
        this.description = description;
        this.date = date;
        this.priorite = priorite;
        this.photoPath = null;
    }
    
    /**
     * Constructeur avec paramètres incluant la photo
     * 
     * @param nom Le nom de la note
     * @param description La description de la note
     * @param date La date de la note
     * @param priorite La priorité de la note (Basse, Moyenne, Haute)
     * @param photoPath Le chemin vers la photo de l'étudiant
     */
    public Note(String nom, String description, String date, String priorite, String photoPath) {
        this.nom = nom;
        this.description = description;
        this.date = date;
        this.priorite = priorite;
        this.photoPath = photoPath;
    }
    
    // Getters et Setters
    
    /**
     * Récupère le nom de la note
     * @return Le nom de la note
     */
    public String getNom() {
        return nom;
    }
    
    /**
     * Définit le nom de la note
     * @param nom Le nom de la note
     */
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    /**
     * Récupère la description de la note
     * @return La description de la note
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Définit la description de la note
     * @param description La description de la note
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Récupère la date de la note
     * @return La date de la note
     */
    public String getDate() {
        return date;
    }
    
    /**
     * Définit la date de la note
     * @param date La date de la note
     */
    public void setDate(String date) {
        this.date = date;
    }
    
    /**
     * Récupère la priorité de la note
     * @return La priorité de la note
     */
    public String getPriorite() {
        return priorite;
    }
    
    /**
     * Définit la priorité de la note
     * @param priorite La priorité de la note (Basse, Moyenne, Haute)
     */
    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }
    
    /**
     * Récupère le chemin vers la photo de l'étudiant
     * @return Le chemin vers la photo
     */
    public String getPhotoPath() {
        return photoPath;
    }
    
    /**
     * Définit le chemin vers la photo de l'étudiant
     * @param photoPath Le chemin vers la photo
     */
    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }
    
    /**
     * Méthode toString pour l'affichage
     * @return Une représentation textuelle de la note
     */
    @Override
    public String toString() {
        return "Note{" +
                "nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", date='" + date + '\'' +
                ", priorite='" + priorite + '\'' +
                ", photoPath='" + photoPath + '\'' +
                '}';
    }
}

