package ma.enset.compteservice.service;

public class CompteNotFoundException extends RuntimeException {

    public CompteNotFoundException(String id) {
        super("Compte introuvable : " + id);
    }
}
