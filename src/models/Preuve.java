package models;

import models.enums.TypePreuve;


public class Preuve implements Affichable {

    private int        id;
    private TypePreuve type;
    private String     description;
    private String     dateCollecte;
    private String     lieu;
    private int        affaireId;

    public Preuve(int id, String typeStr, String description, String lieu, int affaireId) {
        this.id          = id;
        this.type        = TypePreuve.fromLibelle(typeStr);
        this.description = description;
        this.lieu        = lieu;
        this.affaireId   = affaireId;
        this.dateCollecte = java.time.LocalDate.now().toString();
    }

    public Preuve(int id, TypePreuve type, String description, String lieu, int affaireId) {
        this.id          = id;
        this.type        = type;
        this.description = description;
        this.lieu        = lieu;
        this.affaireId   = affaireId;
        this.dateCollecte = java.time.LocalDate.now().toString();
    }


    @Override
    public void afficherDetails() {
        afficherPreuve();
    }

    public void afficherPreuve() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║            FICHE PREUVE                  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf ("║ ID         : %-27d ║%n", id);
        System.out.printf ("║ Type       : %-27s ║%n", type.getLibelle());
        System.out.printf ("║ Lieu       : %-27s ║%n", lieu);
        System.out.printf ("║ Date       : %-27s ║%n", dateCollecte);
        System.out.printf ("║ Affaire    : #%-26d ║%n", affaireId);
        System.out.printf ("║ Description: %-27s ║%n",
            description.length() > 27 ? description.substring(0, 24) + "..." : description);
        System.out.println("╚══════════════════════════════════════════╝");
    }

    @Override
    public String toResume() {
        return String.format("[#%d] %s | %s | Affaire: #%d | Collecté le: %s",
            id, type.getLibelle(), lieu, affaireId, dateCollecte);
    }


    public int        getId()           { return id; }
    public TypePreuve getTypeEnum()     { return type; }
    public String     getType()         { return type.getLibelle(); }
    public String     getDescription()  { return description; }
    public String     getDateCollecte() { return dateCollecte; }
    public String     getLieu()         { return lieu; }
    public int        getAffaireId()    { return affaireId; }

    public void setType(String typeStr)    { this.type        = TypePreuve.fromLibelle(typeStr); }
    public void setType(TypePreuve type)   { this.type        = type; }
    public void setDescription(String d)   { this.description = d; }
    public void setLieu(String lieu)       { this.lieu        = lieu; }
    public void setAffaireId(int id)       { this.affaireId   = id; }

    @Override
    public String toString() {
        return toResume();
    }
}
