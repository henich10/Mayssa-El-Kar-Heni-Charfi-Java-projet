package models;

public abstract class Personne implements Affichable {

    protected int    id;
    protected String nom;
    protected String prenom;
    protected int    age;

 
  
    public Personne(int id, String nom, String prenom, int age) {
        this.id     = id;
        this.nom    = nom;
        this.prenom = prenom;
        this.age    = age;
    }


    public String getNomComplet() {
        return prenom + " " + nom.toUpperCase();
    }

    @Override
    public abstract void afficherDetails();

    @Override
    public String toResume() {
        return String.format("[%d] %s", id, getNomComplet());
    }


    public int    getId()     { return id; }
    public String getNom()    { return nom; }
    public String getPrenom() { return prenom; }
    public int    getAge()    { return age; }


    public void setNom(String nom)       { this.nom    = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setAge(int age)          { this.age    = age; }

    @Override
    public String toString() {
        return toResume();
    }
}
