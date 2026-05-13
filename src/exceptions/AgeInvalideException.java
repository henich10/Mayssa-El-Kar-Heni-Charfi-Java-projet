package exceptions;


public class AgeInvalideException extends PoliceSystemException {

    private final int age;

    public AgeInvalideException(int age) {
        super("Âge invalide : " + age
              + ". L'âge doit être compris entre 0 et 120 ans.");
        this.age = age;
    }

    public int getAge() { return age; }
}
