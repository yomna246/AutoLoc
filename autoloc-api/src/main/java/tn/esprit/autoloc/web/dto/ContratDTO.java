package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record ContratDTO(
        Long idContrat,

        @NotNull(message = "La date de signature est obligatoire")
        LocalDate dateSignature,

        @NotNull(message = "Le montant total est obligatoire")
        @DecimalMin(value = "0.0", inclusive = false, message = "Le montant total doit être supérieur à 0")
        @Digits(integer = 8, fraction = 2, message = "Le montant total doit avoir au plus 2 décimales")
        BigDecimal montantTotal,

        boolean valide,

        @Valid
        Set<PaiementDTO> paiements
) {
}