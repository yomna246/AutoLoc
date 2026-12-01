package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class, uses = EmployeMapper.class)
public interface AgenceMapper {

    @Mapping(target = "employes", ignore = true)
    AgenceDTO toDto(Agence agence);

    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", source = "employes",
            defaultExpression = "java(new java.util.ArrayList<>())")
    Agence toEntity(AgenceDTO dto);

    List<AgenceDTO> toDtoList(List<Agence> agences);

    List<Agence> toEntityList(List<AgenceDTO> dtos);
}