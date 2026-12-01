package tn.esprit.autoloc.web.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class, uses = PaiementMapper.class)
public interface ContratMapper {

    ContratDTO toDto(Contrat contrat);

    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", source = "paiements",
            defaultExpression = "java(new java.util.HashSet<>())")
    Contrat toEntity(ContratDTO dto);

    List<ContratDTO> toDtoList(List<Contrat> contrats);

    List<Contrat> toEntityList(List<ContratDTO> dtos);

    // Chaque paiement doit pointer vers son contrat
    @AfterMapping
    default void lierPaiements(@MappingTarget Contrat contrat) {
        if (contrat.getPaiements() != null) {
            contrat.getPaiements().forEach(paiement -> paiement.setContrat(contrat));
        }
    }
}