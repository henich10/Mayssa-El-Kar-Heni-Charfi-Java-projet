package models.enums;


public enum TypePreuve {
    PHYSIQUE("Physique"),
    NUMERIQUE("Numérique"),
    TEMOIGNAGE("Témoignage"),
    DOCUMENT("Document"),
    ADN("ADN"),
    ENREGISTREMENT("Enregistrement"),
    PHOTO("Photo"),
    VIDEO("Vidéo");

    private final String libelle;

    TypePreuve(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }

    public static TypePreuve fromLibelle(String libelle) {
        for (TypePreuve t : values()) {
            if (t.libelle.equalsIgnoreCase(libelle) || t.name().equalsIgnoreCase(libelle)) {
                return t;
            }
        }
        return PHYSIQUE;
    }
}