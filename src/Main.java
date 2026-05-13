import services.AgentService;
import services.AffaireService;
import services.SuspectService;
import services.RapportService;
import models.*;
import models.enums.*;
import exceptions.*;

import java.util.Scanner;

public class Main {

    static AgentService   agentService   = new AgentService();
    static AffaireService affaireService = new AffaireService();
    static SuspectService suspectService = new SuspectService();
    static RapportService rapportService = new RapportService();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        chargerDonneesDemo();
        boolean running = true;
        while (running) {
            afficherMenuPrincipal();
            int choix = lireInt();
            switch (choix) {
                case 1: agentService.menu(sc); break;
                case 2: affaireService.menu(sc); break;
                case 3: suspectService.menu(sc); break;
                case 4: rapportService.menuPreuves(sc); break;
                case 5: rapportService.menuRapports(sc, affaireService, agentService, suspectService); break;
                case 6: afficherArchives(); break;
                case 7:
                    System.out.println("\n  Au revoir ! Système fermé.");
                    running = false;
                    break;
                default:
                    System.out.println("  Choix invalide. Veuillez réessayer.");
            }
        }
        sc.close();
    }

    static void afficherMenuPrincipal() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                                              ║");
        System.out.println("║         SYSTÈME DE GESTION POLICIÈRE         ║");
        System.out.println("║                                              ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║                                              ║");
        System.out.println("║   1.      Gestion des Agents                 ║");
        System.out.println("║   2.      Gestion des Affaires               ║");
        System.out.println("║   3.      Gestion des Suspects               ║");
        System.out.println("║   4.      Gestion des Preuves                ║");
        System.out.println("║   5.      Générer un Rapport                 ║");
        System.out.println("║   6.      Archives                           ║");
        System.out.println("║   9.      Quitter                            ║");
        System.out.println("║                                              ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.print("   Votre choix : ");
    }

    static void afficherArchives() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║                   ARCHIVES                   ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        boolean found = false;
        for (Affaire a : affaireService.getAffaires()) {
            if (a.getStatutEnum().estArchivable()) {
                System.out.println("║  " + a + " ║");
                found = true;
            }
        }
        if (!found) System.out.println("║  Aucune affaire archivée pour le moment.     ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }

  
   

   
    static void afficherDemoExceptions() {
        System.out.println("\n" + "═".repeat(56));
        System.out.println("   DÉMO EXCEPTIONS — Hiérarchie & Cas métier");
        System.out.println("═".repeat(56));

        System.out.println("\n  Hiérarchie des exceptions du système :\n");
        System.out.println("  Exception (Java)");
        System.out.println("  └── PoliceSystemException          ← classe de base");
        System.out.println("       ├── EntiteIntrouvableException ← agent/suspect/affaire absent");
        System.out.println("       ├── DonneeInvalideException    ← saisie vide, trop courte...");
        System.out.println("       ├── AffaireClotureeException   ← opération sur affaire fermée");
        System.out.println("       ├── AgentOccupeException       ← agent surchargé");
        System.out.println("       └── AgeInvalideException       ← âge hors limites");

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 1 — Rechercher un agent avec un badge inexistant");
        System.out.println("─".repeat(56));
        try {
            Agent a = agentService.trouverParBadgeOuException(9999);
            System.out.println("  Agent trouvé : " + a);
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getClass().getSimpleName() + " : " + e.getMessage());
            System.out.println("    → Type entité : " + e.getTypeEntite()
                             + "  |  ID demandé : #" + e.getIdentifiant());
        }

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 2 — Créer un suspect avec un nom vide");
        System.out.println("─".repeat(56));
        try {
            validerChaine("Nom", "");
        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ " + e.getClass().getSimpleName() + " : " + e.getMessage());
            System.out.println("    → Champ concerné : " + e.getChamp());
        }

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 3 — Enregistrer un suspect avec un âge négatif (-5)");
        System.out.println("─".repeat(56));
        try {
            validerAge(-5);
        } catch (AgeInvalideException e) {
            System.out.println("  ✘ " + e.getClass().getSimpleName() + " : " + e.getMessage());
            System.out.println("    → Âge reçu : " + e.getAge());
        }

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 4 — Assigner un agent à une affaire déjà Résolue");
        System.out.println("─".repeat(56));
        try {
            Affaire affaireResolue = affaireService.getAffaires().get(2);
            System.out.println("  Affaire ciblée : " + affaireResolue.toResume());
            if (affaireResolue.getStatutEnum().estArchivable()) {
                throw new AffaireClotureeException(affaireResolue.getId());
            }
        } catch (AffaireClotureeException e) {
            System.out.println("  ✘ " + e.getClass().getSimpleName() + " : " + e.getMessage());
            System.out.println("    → Affaire ID : #" + e.getAffaireId());
        }

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 5 — Affecter l'agent badge #1001 (déjà sur 3 affaires)");
        System.out.println("─".repeat(56));
        try {
            final int LIMITE_AFFAIRES = 2;
            int badge = 1001;
            long nbAffaires = affaireService.getAffaires().stream()
                .filter(a -> a.getAgentResponsable() == badge)
                .count();
            System.out.println("  Affaires en charge : " + nbAffaires + "  |  Limite : " + LIMITE_AFFAIRES);
            if (nbAffaires >= LIMITE_AFFAIRES) {
                throw new AgentOccupeException(badge, (int) nbAffaires);
            }
        } catch (AgentOccupeException e) {
            System.out.println("  ✘ " + e.getClass().getSimpleName() + " : " + e.getMessage());
            System.out.println("    → Badge : #" + e.getBadgeAgent()
                             + "  |  Nb affaires : " + e.getNbAffaires());
        }

        System.out.println("\n" + "─".repeat(56));
        System.out.println("  CAS 6 — Catch générique (PoliceSystemException)");
        System.out.println("         toutes les exceptions métier sont attrapées ici");
        System.out.println("─".repeat(56));
        try {
            // Lance délibérément une EntiteIntrouvableException
            agentService.trouverParBadgeOuException(0);
        } catch (PoliceSystemException e) {
            // On attrape la classe mère → couvre toutes les sous-classes
            System.out.println("  ✔ PoliceSystemException capturée !");
            System.out.println("    Classe réelle     : " + e.getClass().getSimpleName());
            System.out.println("    Message           : " + e.getMessage());
        }

        System.out.println("\n" + "═".repeat(56));
        System.out.println("   Fin de la démonstration Exceptions.");
        System.out.println("═".repeat(56));
    }


    public static void validerChaine(String champ, String valeur) throws DonneeInvalideException {
        if (valeur == null || valeur.isBlank())
            throw new DonneeInvalideException(champ, "ne peut pas être vide");
        if (valeur.length() < 2)
            throw new DonneeInvalideException(champ, "trop court (minimum 2 caractères)");
    }

    public static void validerAge(int age) throws AgeInvalideException {
        if (age < 0 || age > 120)
            throw new AgeInvalideException(age);
    }

   
    static void chargerDonneesDemo() {
        agentService.getAgents().add(new Agent(1001, "Dridi",   "Skander", GradeAgent.CAPITAINE,  "Enquêtes"));
        agentService.getAgents().add(new Agent(1002, "Targui",  "Karim",   GradeAgent.LIEUTENANT, "Cybercrime"));
        agentService.getAgents().add(new Agent(1003, "Benali",  "Mohamed", GradeAgent.INSPECTEUR, "Patrouille"));

        Affaire a1 = new Affaire(1, "Vol",       "Vol à main armée dans une bijouterie", "Rue de la Paix, Ezzahra");
        a1.setStatut(StatutAffaire.EN_COURS); a1.setAgentResponsable(1001);
        affaireService.getAffaires().add(a1);

        Affaire a2 = new Affaire(2, "Homicide",  "Corps retrouvé dans le parc municipal", "Parc Monceau, Sidi Bou Said");
        a2.setStatut(StatutAffaire.OUVERTE);  a2.setAgentResponsable(1001);
        affaireService.getAffaires().add(a2);

        Affaire a3 = new Affaire(3, "Cybercrime","Piratage du système bancaire régional", "En ligne");
        a3.setStatut(StatutAffaire.RESOLUE);  a3.setAgentResponsable(1002);
        affaireService.getAffaires().add(a3);

        Suspect s1 = new Suspect(1, "Abdallah", "Mostafa", 34, "Cheveux noirs, cicatrice joue gauche, 1m80", 1);
        s1.ajouterAntecedent("Vol avec violence - 2019");
        s1.setStatut(StatutSuspect.EN_GARDE_A_VUE);
        suspectService.getSuspects().add(s1);

        Suspect s2 = new Suspect(2, "Guidara", "Marwen", 28, "Tatouages bras droit, blouson rouge", 1);
        s2.setStatut(StatutSuspect.RECHERCHE);
        suspectService.getSuspects().add(s2);

        Suspect s3 = new Suspect(3, "Benamor", "Malek", 22, "Lunettes rondes, sac à dos bleu", 3);
        s3.ajouterAntecedent("Fraude informatique - 2021");
        s3.ajouterAntecedent("Intrusion système - 2022");
        s3.setStatut(StatutSuspect.INCULPE);
        suspectService.getSuspects().add(s3);

        agentService.setNextBadge(1004);
        affaireService.setNextId(4);
        suspectService.setNextId(4);
    }

    static int lireInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }
}
