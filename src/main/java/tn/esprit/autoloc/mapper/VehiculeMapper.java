
package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "idEquipements", source = "equipements")
    VehiculeDTO toDto(Vehicule vehicule);

    List<VehiculeDTO> toDtoList(Collection<Vehicule> vehicules);

    default List<Long> mapEquipements(List<Equipement> equipements) {
        if (equipements == null) {
            return null;
        }

        return equipements.stream()
                .map(Equipement::getIdEquipement)
                .collect(Collectors.toList());
    }
}
