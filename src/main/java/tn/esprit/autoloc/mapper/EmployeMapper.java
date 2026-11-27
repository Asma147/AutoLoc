
package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    EmployeDTO toDto(Employe employe);

    List<EmployeDTO> toDtoList(Collection<Employe> employes);
}
