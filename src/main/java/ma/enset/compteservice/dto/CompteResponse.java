package ma.enset.compteservice.dto;

import ma.enset.compteservice.entities.TypeCompte;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Compte renvoyé au client. */
public record CompteResponse(
        String id,
        LocalDateTime dateCreation,
        BigDecimal solde,
        TypeCompte type,
        String devise) {
}
