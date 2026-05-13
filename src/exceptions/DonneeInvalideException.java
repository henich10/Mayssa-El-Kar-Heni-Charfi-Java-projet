package exceptions;


public class DonneeInvalideException extends PoliceSystemException {

    private final String champ;

    public DonneeInvalideException(String champ, String raison) {
        super("Donnée invalide — " + champ + " : " + raison);
        this.champ = champ;
    }

    public String getChamp() { return champ; }
}
