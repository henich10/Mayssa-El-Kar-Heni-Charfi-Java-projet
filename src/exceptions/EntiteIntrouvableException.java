package exceptions;


public class EntiteIntrouvableException extends PoliceSystemException {

    private final String typeEntite;
    private final int    identifiant;

    public EntiteIntrouvableException(String typeEntite, int identifiant) {
        super(typeEntite + " introuvable : identifiant #" + identifiant);
        this.typeEntite   = typeEntite;
        this.identifiant  = identifiant;
    }

    public String getTypeEntite()  { return typeEntite; }
    public int    getIdentifiant() { return identifiant; }
}
