package models.enums;


public enum StatutAffaire {
    OUVERTE("Ouverte"),
    EN_COURS("En cours"),
    SUSPENDUE("Suspendue"),
    RESOLUE("Résolue"),
    CLASSEE("Classée");

    private final String libelle;

    StatutAffaire(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }

    public static StatutAffaire fromLibelle(String libelle) {
        for (StatutAffaire s : values()) {
            if (s.libelle.equalsIgnoreCase(libelle) || s.name().equalsIgnoreCase(libelle)) {
                return s;
            }
        }
        return OUVERTE;
    }

    public boolean estArchivable() {
        return this == RESOLUE || this == CLASSEE;
    }
}
