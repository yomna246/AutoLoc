package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface PaiementMapper {

    @Mapping(target = "contratId", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement paiement);

    // Le contrat est renseigné par ContratMapper (lien parent/enfant)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementDTO dto);

    List<PaiementDTO> toDtoList(List<Paiement> paiements);

    List<Paiement> toEntityList(List<PaiementDTO> dtos);
}