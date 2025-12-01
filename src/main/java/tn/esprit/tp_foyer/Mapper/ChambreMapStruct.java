package tn.esprit.tp_foyer.Mapper;

import org.mapstruct.*;
import tn.esprit.tp_foyer.Dto.ChambreDto;
import tn.esprit.tp_foyer.Entities.Chambre;

import java.util.List;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChambreMapStruct {

    @Mapping(source = "bloc.idBloc", target = "blocId")
    @Mapping(source = "bloc.nomBloc", target = "blocNom")
    @Mapping(target = "nombreReservations", expression = "java(chambre.getReservations() != null ? chambre.getReservations().size() : null)")
    ChambreDto toDTO(Chambre chambre);

    @Mapping(target = "bloc", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Chambre toEntity(ChambreDto dto);

    List<ChambreDto> toDTOList(List<Chambre> chambres);

    List<Chambre> toEntityList(List<ChambreDto> dtos);

    @Mapping(target = "idChambre", ignore = true)
    @Mapping(target = "bloc", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(ChambreDto dto, @MappingTarget Chambre chambre);
}

