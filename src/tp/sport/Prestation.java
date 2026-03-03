package tp.sport;

public class Prestation {

    private String code;
    private String libelle;
    private double prix;

    public Prestation(String code, String libelle, double prix) {
        this.code = code;
        this.libelle = libelle;
        this.prix = prix;
    }

    public String getCode() {
        return this.code;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public double getPrix() {
        return this.prix;
    }

    @Override
    public String toString() {
        String texte = "Prestation : ";
        texte = texte + "code=" + this.code;
        texte = texte + ", libelle=" + this.libelle;
        texte = texte + ", prix=" + this.prix + "€";
        return texte;
    }
}
