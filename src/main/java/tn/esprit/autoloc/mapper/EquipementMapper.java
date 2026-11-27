
package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDTO toDto(Equipement equipement);

    List<EquipementDTO> toDtoList(Collection<Equipement> equipements);
}
