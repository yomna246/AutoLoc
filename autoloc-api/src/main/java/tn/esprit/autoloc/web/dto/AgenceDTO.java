package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record AgenceDTO(
        Long idAgence,

        @NotBlank(message = "Le nom de l'agence est obligatoire")
        @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
        String nom,

        @Size(max = 100, message = "La ville ne doit pas dépasser 100 caractères")
        String ville,

        @Size(max = 255, message = "L'adresse ne doit pas dépasser 255 caractères")
        String adresse,

        @NotBlank(message = "Le téléphone est obligatoire")
        @Pattern(regexp = "^\\+?[0-9 ]{8,15}$",
                message = "Le téléphone doit contenir entre 8 et 15 chiffres (espaces autorisés)")
        String telephone,

        @Min(value = 0, message = "L'effectif ne peut pas être négatif")
        int effectif,

        // Utilisé uniquement en entrée (PUT /agences/{id}/employes)
        @Valid
        List<EmployeDTO> employes
) {
}