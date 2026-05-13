package services;

import exceptions.DonneeInvalideException;
import exceptions.EntiteIntrouvableException;
import models.Agent;
import models.enums.GradeAgent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AgentService {
    private List<Agent> agents = new ArrayList<>();
    private int nextBadge = 1001;
    private List<Integer> badgesLiberes = new ArrayList<>();

    private int prochainBadge() {
        if (!badgesLiberes.isEmpty()) {
            Collections.sort(badgesLiberes);
            return badgesLiberes.remove(0);
        }
        return nextBadge++;
    }

    public void menu(Scanner sc) {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔══════════════════════════════════╗");
            System.out.println("║       GESTION DES AGENTS         ║");
            System.out.println("╠══════════════════════════════════╣");
            System.out.println("║  1. Ajouter un Agent             ║");
            System.out.println("║  2. Afficher tous les Agents     ║");
            System.out.println("║  3. Rechercher un Agent          ║");
            System.out.println("║  4. Modifier un Agent            ║");
            System.out.println("║  5. Supprimer un Agent           ║");
            System.out.println("║  6. Retour                       ║");
            System.out.println("╚══════════════════════════════════╝");
            System.out.print("Votre choix : ");
            int choix = lireInt(sc);
            switch (choix) {
                case 1: ajouterAgent(sc); break;
                case 2: afficherTous(); break;
                case 3: rechercherAgent(sc); break;
                case 4: modifierAgent(sc); break;
                case 5: supprimerAgent(sc); break;
                case 6: retour = true; break;
                default: System.out.println("  Choix invalide.");
            }
        }
    }

    private void ajouterAgent(Scanner sc) {
        System.out.println("\n--- Ajouter un Agent ---");
        try {
            System.out.print("Nom       : "); String nom = sc.nextLine().trim();
            validerChaine("Nom", nom);

            System.out.print("Prénom    : "); String prenom = sc.nextLine().trim();
            validerChaine("Prénom", prenom);

            System.out.print("Grade (1-Inspecteur  2-Lieutenant  3-Capitaine  4-Commissaire) : ");
            GradeAgent[] grades = { GradeAgent.INSPECTEUR, GradeAgent.LIEUTENANT,
                                    GradeAgent.CAPITAINE,  GradeAgent.COMMISSAIRE };
            int g = lireInt(sc) - 1;
            if (g < 0 || g >= grades.length)
                throw new DonneeInvalideException("Grade", "choix hors plage (1-4)");
            GradeAgent grade = grades[g];

            System.out.print("Département (1-Enquêtes  2-Patrouille  3-Cybercrime  4-Criminel) : ");
            String[] depts = {"Enquêtes", "Patrouille", "Cybercrime", "Criminel"};
            int d = lireInt(sc) - 1;
            if (d < 0 || d >= depts.length)
                throw new DonneeInvalideException("Département", "choix hors plage (1-4)");

            int badge = prochainBadge();
            Agent a = new Agent(badge, nom, prenom, grade, depts[d]);
            agents.add(a);
            System.out.println("  ✔ Agent ajouté avec succès !");
            a.afficherDetails();

        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ Erreur : " + e.getMessage());
        }
    }

    private void afficherTous() {
        if (agents.isEmpty()) { System.out.println("   Aucun agent enregistré."); return; }
        System.out.println("\n--- Liste des Agents (" + agents.size() + ") ---");
        for (Agent a : agents) System.out.println(a);
    }

    private void rechercherAgent(Scanner sc) {
        System.out.print("Numéro de badge : ");
        int badge = lireInt(sc);
        try {
            Agent a = trouverParBadgeOuException(badge);
            a.afficherDetails();
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void modifierAgent(Scanner sc) {
        System.out.print("Badge de l'agent à modifier : ");
        int badge = lireInt(sc);
        try {
            Agent a = trouverParBadgeOuException(badge);
            System.out.println("1-Nom  2-Prénom  3-Grade  4-Département  5-Statut");
            int choix = lireInt(sc);
            switch (choix) {
                case 1:
                    System.out.print("Nouveau nom : ");
                    String nom = sc.nextLine().trim();
                    validerChaine("Nom", nom);
                    a.setNom(nom); break;
                case 2:
                    System.out.print("Nouveau prénom : ");
                    String prenom = sc.nextLine().trim();
                    validerChaine("Prénom", prenom);
                    a.setPrenom(prenom); break;
                case 3:
                    System.out.print("Nouveau grade : ");
                    a.setGrade(sc.nextLine().trim()); break;
                case 4:
                    System.out.print("Nouveau département : ");
                    a.setDepartement(sc.nextLine().trim()); break;
                case 5:
                    System.out.print("Nouveau statut (Actif/En mission/Repos) : ");
                    a.setStatut(sc.nextLine().trim()); break;
                default: System.out.println("  Choix invalide.");
            }
            System.out.println("  ✔ Agent mis à jour.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ Erreur de saisie : " + e.getMessage());
        }
    }

    private void supprimerAgent(Scanner sc) {
        System.out.print("Badge de l'agent à supprimer : ");
        int badge = lireInt(sc);
        try {
            Agent a = trouverParBadgeOuException(badge);
            agents.remove(a);
            badgesLiberes.add(badge);
            System.out.println("  ✔ Agent badge #" + badge + " supprimé.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    // ── Méthodes utilitaires publiques ────────────────────────────────────────

    /** Retourne null si introuvable (compatibilité ancienne). */
    public Agent trouverParBadge(int badge) {
        for (Agent a : agents) if (a.getBadgeNumber() == badge) return a;
        return null;
    }

    /** Lance une exception si l'agent est introuvable. */
    public Agent trouverParBadgeOuException(int badge) throws EntiteIntrouvableException {
        Agent a = trouverParBadge(badge);
        if (a == null) throw new EntiteIntrouvableException("Agent", badge);
        return a;
    }

    public List<Agent> getAgents()          { return agents; }
    public void setNextBadge(int badge)     { this.nextBadge = badge; }

    // ── Validation ────────────────────────────────────────────────────────────

    private void validerChaine(String champ, String valeur) throws DonneeInvalideException {
        if (valeur == null || valeur.isBlank())
            throw new DonneeInvalideException(champ, "ne peut pas être vide");
        if (valeur.length() < 2)
            throw new DonneeInvalideException(champ, "trop court (minimum 2 caractères)");
    }

    private int lireInt(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }
}
