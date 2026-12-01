package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class, uses = ReferenceMapper.class)
public interface ReservationMapper {

    @Mapping(target = "vehiculeId", source = "vehicule.idVehicule")
    @Mapping(target = "clientId", source = "client.idClient")
    @Mapping(target = "contratId", source = "contrat.idContrat")
    ReservationDTO toDto(Reservation reservation);

    @Mapping(target = "vehicule", source = "vehiculeId")
    @Mapping(target = "client", source = "clientId")
    @Mapping(target = "contrat", source = "contratId")
    Reservation toEntity(ReservationDTO dto);

    List<ReservationDTO> toDtoList(List<Reservation> reservations);

    List<Reservation> toEntityList(List<ReservationDTO> dtos);
}