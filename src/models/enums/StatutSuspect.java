package models.enums;


public enum StatutSuspect {
    RECHERCHE("Recherché"),
    EN_GARDE_A_VUE("En garde à vue"),
    INCULPE("Inculpé"),
    LIBERE("Libéré"),
    CONDAMNE("Condamné"),
    INNOCENTE("Innocenté");

    private final String libelle;

    StatutSuspect(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }

    public static StatutSuspect fromLibelle(String libelle) {
        for (StatutSuspect s : values()) {
            if (s.libelle.equalsIgnoreCase(libelle) || s.name().equalsIgnoreCase(libelle)) {
                return s;
            }
        }
        return RECHERCHE;
    }
}
