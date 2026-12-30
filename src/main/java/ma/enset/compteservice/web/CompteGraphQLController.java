package ma.enset.compteservice.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.compteservice.dto.CompteRequest;
import ma.enset.compteservice.dto.CompteResponse;
import ma.enset.compteservice.service.CompteService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/** Chaque méthode correspond à une opération de graphql/schema.graphqls. */
@Controller
@RequiredArgsConstructor
public class CompteGraphQLController {

    private final CompteService service;

    @QueryMapping
    public List<CompteResponse> comptes() {
        return service.lister();
    }

    @QueryMapping
    public CompteResponse compte(@Argument String id) {
        return service.consulter(id);
    }

    @MutationMapping
    public CompteResponse creerCompte(@Argument @Valid CompteRequest compte) {
        return service.creer(compte);
    }

    @MutationMapping
    public CompteResponse modifierCompte(@Argument String id, @Argument @Valid CompteRequest compte) {
        return service.modifier(id, compte);
    }

    @MutationMapping
    public boolean supprimerCompte(@Argument String id) {
        service.supprimer(id);
        return true;
    }
}
