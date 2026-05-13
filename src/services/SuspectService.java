package services;

import exceptions.DonneeInvalideException;
import exceptions.EntiteIntrouvableException;
import models.Suspect;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SuspectService {
    private List<Suspect> suspects = new ArrayList<>();
    private int nextId = 1;

    public void menu(Scanner sc) {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║        GESTION DES SUSPECTS          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Ajouter un Suspect               ║");
            System.out.println("║  2. Afficher tous les Suspects       ║");
            System.out.println("║  3. Rechercher un Suspect            ║");
            System.out.println("║  4. Ajouter un antécédent judiciaire ║");
            System.out.println("║  5. Retour                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");
            int choix = lireInt(sc);
            switch (choix) {
                case 1: ajouterSuspect(sc); break;
                case 2: afficherTous(); break;
                case 3: rechercherSuspect(sc); break;
                case 4: ajouterAntecedent(sc); break;
                case 5: retour = true; break;
                default: System.out.println("  Choix invalide.");
            }
        }
    }

    private void ajouterSuspect(Scanner sc) {
        System.out.println("\n--- Nouveau Suspect ---");
        try {
            System.out.print("Nom         : "); String nom = sc.nextLine().trim();
            validerChaine("Nom", nom);

            System.out.print("Prénom      : "); String prenom = sc.nextLine().trim();
            validerChaine("Prénom", prenom);

            System.out.print("Âge         : "); int age = lireInt(sc);
            if (age < 0 || age > 120)
                throw new DonneeInvalideException("Âge", "valeur invalide (" + age + "), doit être entre 0 et 120");

            System.out.print("Signalement : "); String desc = sc.nextLine().trim();
            validerChaine("Signalement", desc);

            System.out.print("ID Affaire  : "); int affaireId = lireInt(sc);
            if (affaireId <= 0)
                throw new DonneeInvalideException("ID Affaire", "doit être un entier positif");

            Suspect s = new Suspect(nextId++, nom, prenom, age, desc, affaireId);
            System.out.print("Adresse (optionnel, Entrée pour passer) : ");
            String adresse = sc.nextLine().trim();
            if (!adresse.isEmpty()) s.setAdresse(adresse);
            suspects.add(s);
            System.out.println("  ✔ Suspect enregistré ! ID : #" + s.getId());

        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ Erreur de saisie : " + e.getMessage());
            nextId--; // annuler l'incrément
        }
    }

    private void afficherTous() {
        if (suspects.isEmpty()) { System.out.println("   Aucun suspect enregistré."); return; }
        System.out.println("\n--- Liste des Suspects (" + suspects.size() + ") ---");
        for (Suspect s : suspects) System.out.println(s);
    }

    private void rechercherSuspect(Scanner sc) {
        System.out.println("Rechercher par : 1-ID  2-Nom  3-Affaire");
        int choix = lireInt(sc);
        try {
            switch (choix) {
                case 1:
                    System.out.print("ID du suspect : ");
                    int id = lireInt(sc);
                    trouverParIdOuException(id).afficherDetails();
                    break;
                case 2:
                    System.out.print("Nom : ");
                    String nom = sc.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (Suspect s : suspects) {
                        if (s.getNom().toLowerCase().contains(nom)
                         || s.getPrenom().toLowerCase().contains(nom)) {
                            System.out.println(s); found = true;
                        }
                    }
                    if (!found) System.out.println("   Aucun suspect trouvé.");
                    break;
                case 3:
                    System.out.print("ID Affaire : ");
                    int affId = lireInt(sc);
                    found = false;
                    for (Suspect s : suspects) {
                        if (s.getAffaireId() == affId) { System.out.println(s); found = true; }
                    }
                    if (!found) System.out.println("   Aucun suspect lié à cette affaire.");
                    break;
                default: System.out.println("  Choix invalide.");
            }
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void ajouterAntecedent(Scanner sc) {
        System.out.print("ID du suspect : ");
        int id = lireInt(sc);
        try {
            Suspect s = trouverParIdOuException(id);
            System.out.print("Antécédent : "); String ant = sc.nextLine().trim();
            validerChaine("Antécédent", ant);
            s.ajouterAntecedent(ant);
        } catch (EntiteIntrouvableException e) {
            System.out.println("  ✘ " + e.getMessage());
        } catch (DonneeInvalideException e) {
            System.out.println("  ✘ Erreur : " + e.getMessage());
        }
    }

    // ── Méthodes publiques ────────────────────────────────────────────────────

    public Suspect trouverParId(int id) {
        for (Suspect s : suspects) if (s.getId() == id) return s;
        return null;
    }

    public Suspect trouverParIdOuException(int id) throws EntiteIntrouvableException {
        Suspect s = trouverParId(id);
        if (s == null) throw new EntiteIntrouvableException("Suspect", id);
        return s;
    }

    public List<Suspect> getSuspects() { return suspects; }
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
