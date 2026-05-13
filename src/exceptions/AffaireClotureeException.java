package exceptions;
public class AffaireClotureeException extends Exception {

    private final int affaireId;

    public AffaireClotureeException(int affaireId) {
        super("Opération refusée : l'affaire #" + affaireId
              + " est clôturée (Résolue ou Classée).");
        this.affaireId = affaireId;
    }

    public int getAffaireId() { return affaireId; }
}
