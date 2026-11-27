
package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement paiement);

    List<PaiementDTO> toDtoList(Collection<Paiement> paiements);
}
