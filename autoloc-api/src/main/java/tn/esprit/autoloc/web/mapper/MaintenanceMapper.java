package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface MaintenanceMapper {

    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance maintenance);

    // Le véhicule est en cascade PERSIST : on ne crée jamais de référence détachée ici
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceDTO dto);

    List<MaintenanceDTO> toDtoList(List<Maintenance> maintenances);

    List<Maintenance> toEntityList(List<MaintenanceDTO> dtos);
}