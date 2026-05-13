package models.enums;


public enum GradeAgent {
    GARDIEN("Gardien de la Paix"),
    BRIGADIER("Brigadier"),
    BRIGADIER_CHEF("Brigadier-Chef"),
    INSPECTEUR("Inspecteur"),
    LIEUTENANT("Lieutenant"),
    CAPITAINE("Capitaine"),
    COMMANDANT("Commandant"),
    COMMISSAIRE("Commissaire");

    private final String libelle;

    GradeAgent(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }

    
    public static GradeAgent fromLibelle(String libelle) {
        for (GradeAgent g : values()) {
            if (g.libelle.equalsIgnoreCase(libelle) || g.name().equalsIgnoreCase(libelle)) {
                return g;
            }
        }
        return GARDIEN;
    }
}
