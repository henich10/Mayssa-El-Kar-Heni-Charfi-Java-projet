package services;

import exceptions.AffaireClotureeException;
import exceptions.DonneeInvalideException;
import exceptions.EntiteIntrouvableException;
import models.Affaire;
import models.enums.StatutAffaire;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AffaireService {
    private List<Affaire> affaires = new ArrayList<>();
    private int nextId = 1;
    private List<Integer> idsLiberes = new ArrayList<>();

    private int prochainId() {
        if (!idsLiberes.isEmpty()) {
            Collections.sort(idsLiberes);
            return idsLiberes.remove(0);
        }
        return nextId++;
    }

    public void menu(Scanner sc) {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║        GESTION DES AFFAIRES          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Ouvrir une nouvelle Affaire      ║");
            System.out.println("║  2. Afficher toutes les Affaires     ║");
            System.out.println("║  3. Rechercher une Affaire (par ID)  ║");
            System.out.println("║  4. Changer le statut d'une Affaire  ║");
            System.out.println("║  5. Assigner un Agent à une Affaire  ║");
            System.out.println("║  6. Supprimer une Affaire            ║");
            System.out.println("║  7. Affaires résolues/archivées      ║");
            System.out.println("║  8. Retour                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");
            int choix = lireInt(sc);
            switch (choix) {
                case 1: ouvrirAffaire(sc); break;
                case 2: afficherTous(); break;
                case 3: rechercherAffaire(sc); break;
                case 4: changerStatut(sc); break;
                case 5: assignerAgent(sc); break;
                case 6: supprimerAffaire(sc); break;
                case 7: afficherResolues(); break;
                case 8: retour = true; break;
                default: System.out.println("  Choix invalide.");
            }
        }
    }

    private void ouvrirAffaire(Scanner sc) {
        System.out.println("\n--- Nouvelle Affaire ---");
        try {
            System.out.print("Type (1-Vol  2-Homicide  3-Agression  4-Fraude  5-Cybercrime  6-Autre) : ");
            String[] types = {"Vol", "Homicide", "Agression", "Fraude", "Cybercrime", "Autre"};
            int t = lireInt(sc) - 1;
            if (t < 0 || t >= types.length)
                throw new DonneeInvalideException("Type", "choix hors plage (1-6)");

            System.out.print("Lieu        : "); String lieu = sc.nextLine().trim();
            validerChaine("Lieu", lieu);

            System.out.print("Description : "); String desc = sc.nextLine().trim();
            validerChaine("Description", desc);

            int id = prochainId();
            Affaire a = new Affaire(id, types[t], desc, lieu);
            affaires.add(a);
            System.out.println("  ✔ Affaire ouverte ! ID attribué : #" + a.getId());
            a.afficherAffaire();

        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ Erreur : " + e.getMessage());
        }
    }

    private void afficherTous() {
        if (affaires.isEmpty()) { System.out.println("   Aucune affaire enregistrée."); return; }
        System.out.println("\n--- Liste des Affaires (" + affaires.size() + ") ---");
        for (Affaire a : affaires) System.out.println(a);
    }

    private void rechercherAffaire(Scanner sc) {
        System.out.print("ID de l'affaire : ");
        int id = lireInt(sc);
        try {
            Affaire a = trouverParIdOuException(id);
            a.afficherAffaire();
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void changerStatut(Scanner sc) {
        System.out.print("ID de l'affaire : ");
        int id = lireInt(sc);
        try {
            Affaire a = trouverParIdOuException(id);
            System.out.print("Nouveau statut (1-Ouverte  2-En cours  3-Suspendue  4-Résolue  5-Classée) : ");
            StatutAffaire[] statuts = StatutAffaire.values();
            int s = lireInt(sc) - 1;
            if (s < 0 || s >= statuts.length)
                throw new DonneeInvalideException("Statut", "choix hors plage (1-5)");
            a.changerStatut(statuts[s]);
        } catch (EntiteIntrouvableException | DonneeInvalideException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void assignerAgent(Scanner sc) {
        System.out.print("ID de l'affaire : ");
        int id = lireInt(sc);
        try {
            Affaire a = trouverParIdOuException(id);
            // Bloquer si l'affaire est clôturée
            if (a.estArchivable())
                throw new AffaireClotureeException(id);
            System.out.print("Badge de l'agent : ");
            int badge = lireInt(sc);
            if (badge <= 0)
                throw new DonneeInvalideException("Badge", "doit être un entier positif");
            a.assignerAgent(badge);
        } catch (EntiteIntrouvableException | DonneeInvalideException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (AffaireClotureeException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void supprimerAffaire(Scanner sc) {
        System.out.print("ID de l'affaire à supprimer : ");
        int id = lireInt(sc);
        try {
            Affaire a = trouverParIdOuException(id);
            affaires.remove(a);
            idsLiberes.add(id);
            System.out.println("  ✔ Affaire #" + id + " supprimée.");
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void afficherResolues() {
        System.out.println("\n--- Affaires Résolues / Classées ---");
        boolean found = false;
        for (Affaire a : affaires) {
            if (a.getStatutEnum().estArchivable()) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) System.out.println("  Aucune affaire résolue ou classée.");
    }

    // ── Méthodes publiques ────────────────────────────────────────────────────

    public Affaire trouverParId(int id) {
        for (Affaire a : affaires) if (a.getId() == id) return a;
        return null;
    }

    public Affaire trouverParIdOuException(int id) throws EntiteIntrouvableException {
        Affaire a = trouverParId(id);
        if (a == null) throw new EntiteIntrouvableException("Affaire", id);
        return a;
    }

    public List<Affaire> getAffaires() { return affaires; }
    public void setNextId(int id)      { this.nextId = id; }

    // ── Validation ────────────────────────────────────────────────────────────

    private void validerChaine(String champ, String valeur) throws DonneeInvalideException {
        if (valeur == null || valeur.isBlank())
            throw new DonneeInvalideException(champ, "ne peut pas être vide");
    }

    private int lireInt(Scanner sc) {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }
}
