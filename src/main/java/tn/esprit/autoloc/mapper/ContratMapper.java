package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.dto.ContratDTO;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    ContratDTO toDto(Contrat contrat);

    List<ContratDTO> toDtoList(Collection<Contrat> contrats);
}