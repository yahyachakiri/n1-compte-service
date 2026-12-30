package ma.enset.compteservice.repositories;

import ma.enset.compteservice.entities.Compte;
import ma.enset.compteservice.entities.TypeCompte;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository repository;

    @Test
    void enregistrerGenereIdEtDate() {
        Compte compte = repository.saveAndFlush(compte(TypeCompte.COURANT));

        assertThat(compte.getId()).isNotBlank();
        assertThat(compte.getDateCreation()).isNotNull();
        assertThat(repository.findById(compte.getId())).isPresent();
    }

    @Test
    void rechercherParType() {
        repository.save(compte(TypeCompte.COURANT));
        Compte epargne = repository.save(compte(TypeCompte.EPARGNE));

        assertThat(repository.findByType(TypeCompte.EPARGNE))
                .extracting(Compte::getId)
                .containsExactly(epargne.getId());
    }

    @Test
    void supprimer() {
        Compte compte = repository.save(compte(TypeCompte.COURANT));

        repository.delete(compte);

        assertThat(repository.findById(compte.getId())).isEmpty();
    }

    private static Compte compte(TypeCompte type) {
        return Compte.builder().solde(new BigDecimal("100.00")).type(type).devise("MAD").build();
    }
}
