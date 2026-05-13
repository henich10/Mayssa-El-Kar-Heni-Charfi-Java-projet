package services;

import models.Preuve;
import models.Rapport;
import models.Affaire;
import models.Agent;
import models.Suspect;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RapportService {
    private List<Preuve> preuves = new ArrayList<>();
    private List<Rapport> rapports = new ArrayList<>();
    private int nextPreuveId = 1;
    private int nextRapportId = 1;

    // === MENU PREUVES ===
    public void menuPreuves(Scanner sc) {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         GESTION DES PREUVES          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Ajouter une Preuve               ║");
            System.out.println("║  2. Afficher toutes les Preuves      ║");
            System.out.println("║  3. Preuves d'une affaire            ║");
            System.out.println("║  4. Retour                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");
            int choix = lireInt(sc);
            switch (choix) {
                case 1: ajouterPreuve(sc); break;
                case 2: afficherToutesPreuves(); break;
                case 3: preuvesDuneAffaire(sc); break;
                case 4: retour = true; break;
                default: System.out.println("  Choix invalide.");
            }
        }
    }

    private void ajouterPreuve(Scanner sc) {
        System.out.println("\n--- Nouvelle Preuve ---");
        System.out.println("Type (1-Photo 2-Vidéo 3-Document 4-Témoignage 5-ADN 6-Arme 7-Autre) : ");
        String[] types = {"Photo", "Vidéo", "Document", "Témoignage", "ADN", "Arme", "Autre"};
        int t = lireInt(sc) - 1;
        String type = (t >= 0 && t < types.length) ? types[t] : "Autre";
        System.out.print("Description : "); String desc = sc.nextLine().trim();
        System.out.print("Lieu collecte : "); String lieu = sc.nextLine().trim();
        System.out.print("ID Affaire  : "); int affId = lireInt(sc);
        Preuve p = new Preuve(nextPreuveId++, type, desc, lieu, affId);
        preuves.add(p);
        System.out.println("  Preuve enregistrée ! ID : #" + p.getId());
    }

    private void afficherToutesPreuves() {
        if (preuves.isEmpty()) { System.out.println("  Aucune preuve enregistrée."); return; }
        System.out.println("\n--- Liste des Preuves (" + preuves.size() + ") ---");
        for (Preuve p : preuves) System.out.println(p);
    }

    private void preuvesDuneAffaire(Scanner sc) {
        System.out.print("ID Affaire : ");
        int affId = lireInt(sc);
        boolean found = false;
        System.out.println("Preuves liées à l'affaire #" + affId + " :");
        for (Preuve p : preuves) {
            if (p.getAffaireId() == affId) { p.afficherPreuve(); found = true; }
        }
        if (!found) System.out.println("   Aucune preuve pour cette affaire.");
    }

    // === MENU RAPPORTS ===
    public void menuRapports(Scanner sc, AffaireService affaireService, AgentService agentService,
                              SuspectService suspectService) {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         GESTION DES RAPPORTS         ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Générer un rapport d'enquête     ║");
            System.out.println("║  2. Afficher tous les rapports       ║");
            System.out.println("║  3. Retour                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");
            int choix = lireInt(sc);
            switch (choix) {
                case 1: genererRapport(sc, affaireService, agentService, suspectService); break;
                case 2: afficherTousRapports(); break;
                case 3: retour = true; break;
                default: System.out.println("   Choix invalide.");
            }
        }
    }

    private void genererRapport(Scanner sc, AffaireService affaireService, AgentService agentService,
                                 SuspectService suspectService) {
        System.out.print("ID de l'affaire : ");
        int affId = lireInt(sc);
        Affaire aff = affaireService.trouverParId(affId);
        if (aff == null) { System.out.println("    Affaire introuvable."); return; }
        System.out.print("Badge de l'agent rédacteur : ");
        int badge = lireInt(sc);
        Agent agent = agentService.trouverParBadge(badge);
        if (agent == null) { System.out.println("   Agent introuvable."); return; }

        // Construction auto du contenu
        StringBuilder contenu = new StringBuilder();
        contenu.append("AFFAIRE : ").append(aff.getType()).append(" - ").append(aff.getLieu()).append("\n");
        contenu.append("Date d'ouverture : ").append(aff.getDateOuverture()).append("\n");
        contenu.append("Statut : ").append(aff.getStatut()).append("\n\n");
        contenu.append("AGENT RESPONSABLE : ").append(agent.getPrenom()).append(" ").append(agent.getNom())
               .append(" (").append(agent.getGrade()).append(")\n\n");
        contenu.append("DESCRIPTION : ").append(aff.getDescription()).append("\n\n");

        // Suspects liés
        List<Suspect> suspectsLies = new ArrayList<>();
        for (Suspect s : suspectService.getSuspects()) {
            if (s.getAffaireId() == affId) suspectsLies.add(s);
        }
        contenu.append("SUSPECTS (").append(suspectsLies.size()).append(") :\n");
        for (Suspect s : suspectsLies) {
            contenu.append("  - ").append(s.getPrenom()).append(" ").append(s.getNom())
                   .append(", ").append(s.getAge()).append(" ans\n");
        }
        contenu.append("\n");

        // Preuves liées
        List<Preuve> preuvesLiees = new ArrayList<>();
        for (Preuve p : preuves) {
            if (p.getAffaireId() == affId) preuvesLiees.add(p);
        }
        contenu.append("PREUVES (").append(preuvesLiees.size()).append(") :\n");
        for (Preuve p : preuvesLiees) {
            contenu.append("  - [").append(p.getType()).append("] ").append(p.getDescription()).append("\n");
        }

        System.out.print("\nCommentaire additionnel (optionnel) : ");
        String commentaire = sc.nextLine().trim();
        if (!commentaire.isEmpty()) contenu.append("\nCOMMENTAIRE : ").append(commentaire);

        Rapport r = new Rapport(nextRapportId++, affId, badge, contenu.toString());
        rapports.add(r);
        r.genererRapport();
        System.out.println("  Rapport #" + r.getId() + " généré et sauvegardé.");
    }

    private void afficherTousRapports() {
        if (rapports.isEmpty()) { System.out.println("   Aucun rapport généré."); return; }
        System.out.println("\n--- Liste des Rapports (" + rapports.size() + ") ---");
        for (Rapport r : rapports) System.out.println(r);
        System.out.print("\nAfficher un rapport complet ? (ID ou 0 pour annuler) : ");
        // handled in main flow
    }

    public List<Preuve> getPreuves() { return preuves; }
    public List<Rapport> getRapports() { return rapports; }

    private int lireInt(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }
}
