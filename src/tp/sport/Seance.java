package tp.sport;

import java.time.LocalDateTime;

public class Seance {

    private int id;
    private String nom;
    private LocalDateTime dateHeure;
    private int capaciteMax;

    public Seance(int id, String nom, LocalDateTime dateHeure, int capaciteMax) {
        this.id = id;
        this.nom = nom;
        this.dateHeure = dateHeure;
        this.capaciteMax = capaciteMax;
    }

    public int getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public LocalDateTime getDateHeure() {
        return this.dateHeure;
    }

    public int getCapaciteMax() {
        return this.capaciteMax;
    }

    @Override
    public String toString() {
        String texte = "Seance : ";
        texte = texte + "id=" + this.id;
        texte = texte + ", nom=" + this.nom;
        texte = texte + ", dateHeure=" + this.dateHeure;
        texte = texte + ", capaciteMax=" + this.capaciteMax;
        return texte;
    }
}