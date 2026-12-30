package ma.enset.compteservice.entities;

import org.springframework.data.rest.core.config.Projection;

import java.math.BigDecimal;

/** Projection Spring Data REST : /data/comptes?projection=resume */
@Projection(name = "resume", types = Compte.class)
public interface CompteResume {

    String getId();

    BigDecimal getSolde();

    TypeCompte getType();
}
