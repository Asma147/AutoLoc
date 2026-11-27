package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.dto.ClientDTO;

import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDTO toDto(Client client);

    List<ClientDTO> toDtoList(Collection<Client> clients);
}