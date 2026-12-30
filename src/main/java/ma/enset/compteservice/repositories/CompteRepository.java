package ma.enset.compteservice.repositories;

import ma.enset.compteservice.entities.Compte;
import ma.enset.compteservice.entities.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes")
public interface CompteRepository extends JpaRepository<Compte, String> {

    @RestResource(path = "par-type")
    List<Compte> findByType(@Param("type") TypeCompte type);
}
