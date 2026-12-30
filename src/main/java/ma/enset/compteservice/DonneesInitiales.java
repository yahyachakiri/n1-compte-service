package ma.enset.compteservice;

import lombok.RequiredArgsConstructor;
import ma.enset.compteservice.entities.Compte;
import ma.enset.compteservice.entities.TypeCompte;
import ma.enset.compteservice.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/** Ajoute quelques comptes au démarrage, car la base H2 est en mémoire. */
@Component
@RequiredArgsConstructor
public class DonneesInitiales implements CommandLineRunner {

    private final CompteRepository repository;

    @Override
    public void run(String... args) {
        repository.saveAll(List.of(
                compte("12000.00", TypeCompte.COURANT, "MAD"),
                compte("45000.50", TypeCompte.EPARGNE, "MAD"),
                compte("830.75", TypeCompte.COURANT, "EUR")));
    }

    private static Compte compte(String solde, TypeCompte type, String devise) {
        return Compte.builder().solde(new BigDecimal(solde)).type(type).devise(devise).build();
    }
}
