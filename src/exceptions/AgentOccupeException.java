package exceptions;


public class AgentOccupeException extends PoliceSystemException {

    private final int badgeAgent;
    private final int nbAffaires;

    public AgentOccupeException(int badgeAgent, int nbAffaires) {
        super("Agent badge #" + badgeAgent + " déjà responsable de "
              + nbAffaires + " affaire(s) en cours — surcharge détectée.");
        this.badgeAgent  = badgeAgent;
        this.nbAffaires  = nbAffaires;
    }

    public int getBadgeAgent() { return badgeAgent; }
    public int getNbAffaires() { return nbAffaires; }
}
