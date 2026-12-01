package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class, uses = ReferenceMapper.class)
public interface EmployeMapper {

    @Mapping(target = "agenceId", source = "agence.idAgence")
    EmployeDTO toDto(Employe employe);

    @Mapping(target = "agence", source = "agenceId")
    Employe toEntity(EmployeDTO dto);

    List<EmployeDTO> toDtoList(List<Employe> employes);

    List<Employe> toEntityList(List<EmployeDTO> dtos);
}