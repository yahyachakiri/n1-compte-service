package ma.enset.compteservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import ma.enset.compteservice.entities.TypeCompte;

import java.math.BigDecimal;

/** Données envoyées par le client pour créer ou modifier un compte. */
public record CompteRequest(
        @NotNull @PositiveOrZero BigDecimal solde,
        @NotNull TypeCompte type,
        @NotNull @Pattern(regexp = "[A-Z]{3}", message = "doit être un code de 3 lettres, par exemple MAD") String devise) {
}
