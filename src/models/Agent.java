package models;

import models.enums.GradeAgent;


 
public class Agent extends Personne {

    private GradeAgent grade;
    private String     departement;
    private String     statut;

    public Agent(int badgeNumber, String nom, String prenom, String gradeStr, String departement) {
        super(badgeNumber, nom, prenom, 0); // âge non utilisé pour les agents
        this.grade       = GradeAgent.fromLibelle(gradeStr);
        this.departement = departement;
        this.statut      = "Actif";
    }

    public Agent(int badgeNumber, String nom, String prenom, GradeAgent grade, String departement) {
        super(badgeNumber, nom, prenom, 0);
        this.grade       = grade;
        this.departement = departement;
        this.statut      = "Actif";
    }


    @Override
    public void afficherDetails() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         FICHE AGENT                  ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf ("║ Badge      : %-23d ║%n", id);
        System.out.printf ("║ Nom        : %-23s ║%n", getNomComplet());
        System.out.printf ("║ Grade      : %-23s ║%n", grade.getLibelle());
        System.out.printf ("║ Département: %-23s ║%n", departement);
        System.out.printf ("║ Statut     : %-23s ║%n", statut);
        System.out.println("╚══════════════════════════════════════╝");
    }

    @Override
    public String toResume() {
        return String.format("[Badge:%d] %s | %s | %s | %s",
            id, getNomComplet(), grade.getLibelle(), departement, statut);
    }


    public int        getBadgeNumber() { return id; }
    public GradeAgent getGradeEnum()   { return grade; }
    public String     getGrade()       { return grade.getLibelle(); }
    public String     getDepartement() { return departement; }
    public String     getStatut()      { return statut; }

    // ── Setters ──────────────────────────────────────────────────────────────

    public void setGrade(String gradeStr)   { this.grade       = GradeAgent.fromLibelle(gradeStr); }
    public void setGrade(GradeAgent grade)  { this.grade       = grade; }
    public void setDepartement(String dep)  { this.departement = dep; }
    public void setStatut(String statut)    { this.statut      = statut; }

    @Override
    public String toString() {
        return toResume();
    }
}
