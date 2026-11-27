
package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Set;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Services.IContrat;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.mapper.ContratMapper;

@Tag(name = "Contrats", description = "Gestion des contrats de location")
@RestController
@RequestMapping("/contrat")
@RequiredArgsConstructor
public class ContratController {

    private final IContrat contratService;
    private final ContratMapper contratMapper;

    @Operation(summary = "Créer un contrat (avec ses paiements éventuels)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addContrat")
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO addContrat(@RequestBody Contrat contrat) {
        return contratMapper.toDto(contratService.addContrat(contrat));
    }

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    @GetMapping("/getContrat")
    public Set<ContratDTO> retrieveContrats() {
        return contratService.retrieveContrat()
                .stream()
                .map(contratMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/getContratById/{id}")
    public ContratDTO retrieveContratById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return contratMapper.toDto(contratService.retrieveById(id));
    }

    @Operation(summary = "Modifier un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat modifié"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateContrat/{id}")
    public ContratDTO updateContrat(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @RequestBody Contrat contrat) {

        contrat.setIdContrat(id);
        return contratMapper.toDto(contratService.updateContrat(contrat));
    }

    @Operation(summary = "Supprimer un contrat (et ses paiements)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat supprimé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/deleteContrat/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteContrat(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.deleteContrat(id);
    }
}
