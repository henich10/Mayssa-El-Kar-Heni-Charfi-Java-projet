package models;

public class Rapport {
    private int id;
    private int affaireId;
    private int agentBadge;
    private String contenu;
    private String dateCreation;

    public Rapport(int id, int affaireId, int agentBadge, String contenu) {
        this.id = id;
        this.affaireId = affaireId;
        this.agentBadge = agentBadge;
        this.contenu = contenu;
        this.dateCreation = java.time.LocalDate.now().toString();
    }

    public void genererRapport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         RAPPORT D'ENQUÊTE #" + id);
        System.out.println("=".repeat(50));
        System.out.println("Date de création : " + dateCreation);
        System.out.println("Affaire N°       : " + affaireId);
        System.out.println("Rédigé par Badge : " + agentBadge);
        System.out.println("-".repeat(50));
        System.out.println("CONTENU :");
        System.out.println(contenu);
        System.out.println("=".repeat(50));
    }

    public void afficherRapport() {
        genererRapport();
    }

    public int getId() { return id; }
    public int getAffaireId() { return affaireId; }
    public int getAgentBadge() { return agentBadge; }
    public String getContenu() { return contenu; }
    public String getDateCreation() { return dateCreation; }

    // Setters
    public void setContenu(String contenu) { this.contenu = contenu; }

    @Override
    public String toString() {
        return String.format("[#%d] Affaire: #%d | Agent: %d | Date: %s",
            id, affaireId, agentBadge, dateCreation);
    }
}
