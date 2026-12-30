package ma.enset.compteservice.mappers;

import ma.enset.compteservice.dto.CompteRequest;
import ma.enset.compteservice.dto.CompteResponse;
import ma.enset.compteservice.entities.Compte;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    public Compte toEntity(CompteRequest request) {
        return Compte.builder()
                .solde(request.solde())
                .type(request.type())
                .devise(request.devise())
                .build();
    }

    public void update(Compte compte, CompteRequest request) {
        compte.setSolde(request.solde());
        compte.setType(request.type());
        compte.setDevise(request.devise());
    }

    public CompteResponse toResponse(Compte compte) {
        return new CompteResponse(
                compte.getId(),
                compte.getDateCreation(),
                compte.getSolde(),
                compte.getType(),
                compte.getDevise());
    }
}
