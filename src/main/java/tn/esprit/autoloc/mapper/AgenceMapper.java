package tn.esprit.autoloc.mapper;

import java.util.Collection;
import java.util.List;

import org.mapstruct.Mapper;

import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    AgenceDTO toDto(Agence agence);

    List<AgenceDTO> toDtoList(Collection<Agence> agences);
}