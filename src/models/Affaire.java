package models;

import models.enums.StatutAffaire;


public class Affaire implements Affichable {

    private int          id;
    private String       type;
    private String       description;
    private String       dateOuverture;
    private String       lieu;
    private StatutAffaire statut;
    private int          agentResponsable;

    public Affaire(int id, String type, String description, String lieu) {
        this.id               = id;
        this.type             = type;
        this.description      = description;
        this.lieu             = lieu;
        this.dateOuverture    = java.time.LocalDate.now().toString();
        this.statut           = StatutAffaire.OUVERTE;
        this.agentResponsable = -1;
    }


    public void changerStatut(StatutAffaire nouveauStatut) {
        this.statut = nouveauStatut;
        System.out.println("  Statut de l'affaire #" + id + " → " + nouveauStatut.getLibelle());
    }

    /** Compatibilité avec l'ancien code (String). */
    public void changerStatut(String statutStr) {
        changerStatut(StatutAffaire.fromLibelle(statutStr));
    }

    public void assignerAgent(int badge) {
        this.agentResponsable = badge;
        System.out.println("  Agent badge #" + badge + " assigné à l'affaire #" + id);
    }

    public boolean estArchivable() {
        return statut.estArchivable();
    }


    @Override
    public void afficherDetails() {
        afficherAffaire();
    }

    public void afficherAffaire() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║           FICHE AFFAIRE                  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf ("║ ID         : %-27d ║%n", id);
        System.out.printf ("║ Type       : %-27s ║%n", type);
        System.out.printf ("║ Lieu       : %-27s ║%n", lieu);
        System.out.printf ("║ Date       : %-27s ║%n", dateOuverture);
        System.out.printf ("║ Statut     : %-27s ║%n", statut.getLibelle());
        System.out.printf ("║ Agent      : %-27s ║%n",
            agentResponsable == -1 ? "Non assigné" : "Badge #" + agentResponsable);
        System.out.printf ("║ Description: %-27s ║%n",
            description.length() > 28 ? description.substring(0, 25) + "..." : description);
        System.out.println("╚══════════════════════════════════════════╝");
    }

    @Override
    public String toResume() {
        return String.format("[#%d] %s | %s | %s | Agent: %s",
            id, type, lieu, statut.getLibelle(),
            agentResponsable == -1 ? "Non assigné" : "Badge #" + agentResponsable);
    }


    public int          getId()               { return id; }
    public String       getType()             { return type; }
    public String       getDescription()      { return description; }
    public String       getDateOuverture()    { return dateOuverture; }
    public String       getLieu()             { return lieu; }
    public StatutAffaire getStatutEnum()      { return statut; }
    public String       getStatut()           { return statut.getLibelle(); }
    public int          getAgentResponsable() { return agentResponsable; }


    public void setType(String type)             { this.type        = type; }
    public void setDescription(String desc)      { this.description = desc; }
    public void setLieu(String lieu)             { this.lieu        = lieu; }
    public void setStatut(String s)              { this.statut      = StatutAffaire.fromLibelle(s); }
    public void setStatut(StatutAffaire s)       { this.statut      = s; }
    public void setAgentResponsable(int badge)   { this.agentResponsable = badge; }

    @Override
    public String toString() {
        return toResume();
    }
}