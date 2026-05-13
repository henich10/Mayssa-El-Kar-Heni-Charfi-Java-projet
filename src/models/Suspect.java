package models;

import models.enums.StatutSuspect;
import java.util.ArrayList;
import java.util.List;


public class Suspect extends Personne {

    private String         description;
    private String         adresse;
    private StatutSuspect  statut;
    private List<String>   casierJudiciaire;
    private int            affaireId;

    public Suspect(int id, String nom, String prenom, int age, String description, int affaireId) {
        super(id, nom, prenom, age);
        this.description     = description;
        this.affaireId       = affaireId;
        this.adresse         = "Inconnue";
        this.statut          = StatutSuspect.RECHERCHE;
        this.casierJudiciaire = new ArrayList<>();
    }


    public void ajouterAntecedent(String antecedent) {
        casierJudiciaire.add(antecedent);
        System.out.println("  Antécédent ajouté au casier de " + getNomComplet());
    }

    public void changerStatut(StatutSuspect nouveauStatut) {
        this.statut = nouveauStatut;
        System.out.println("  Statut du suspect " + getNomComplet() + " → " + nouveauStatut.getLibelle());
    }


    @Override
    public void afficherDetails() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║           FICHE SUSPECT                  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf ("║ ID         : %-27d ║%n", id);
        System.out.printf ("║ Nom        : %-27s ║%n", getNomComplet());
        System.out.printf ("║ Âge        : %-27d ║%n", age);
        System.out.printf ("║ Adresse    : %-27s ║%n", adresse);
        System.out.printf ("║ Statut     : %-27s ║%n", statut.getLibelle());
        System.out.printf ("║ Affaire    : #%-26d ║%n", affaireId);
        System.out.printf ("║ Signalement: %-27s ║%n",
            description.length() > 27 ? description.substring(0, 24) + "..." : description);
        System.out.println("╠══════════════════════════════════════════╣");
        if (casierJudiciaire.isEmpty()) {
            System.out.println("║ Casier     : Aucun antécédent            ║");
        } else {
            System.out.println("║ Casier judiciaire :                      ║");
            for (String a : casierJudiciaire) {
                System.out.printf("║   - %-36s ║%n",
                    a.length() > 37 ? a.substring(0, 34) + "..." : a);
            }
        }
        System.out.println("╚══════════════════════════════════════════╝");
    }

    @Override
    public String toResume() {
        return String.format("[#%d] %s | %d ans | Statut: %s | Affaire: #%d | Casier: %d entrée(s)",
            id, getNomComplet(), age, statut.getLibelle(), affaireId, casierJudiciaire.size());
    }


    public String        getDescription()     { return description; }
    public String        getAdresse()         { return adresse; }
    public StatutSuspect getStatutEnum()      { return statut; }
    public String        getStatut()          { return statut.getLibelle(); }
    public List<String>  getCasierJudiciaire(){ return casierJudiciaire; }
    public int           getAffaireId()       { return affaireId; }


    public void setDescription(String description) { this.description = description; }
    public void setAdresse(String adresse)         { this.adresse     = adresse; }
    public void setStatut(StatutSuspect statut)    { this.statut      = statut; }
    public void setStatut(String statutStr)        { this.statut      = StatutSuspect.fromLibelle(statutStr); }
    public void setAffaireId(int affaireId)        { this.affaireId   = affaireId; }

    @Override
    public String toString() {
        return toResume();
    }
}
