package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Services.IAgence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;

@Tag(name = "Agences", description = "Gestion des agences")
@RestController
@RequestMapping("/agence")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgence agenceService;
    private final AgenceMapper agenceMapper;

    @Operation(summary = "Créer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addAgence")
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO addAgence(@RequestBody Agence agence) {
        return agenceMapper.toDto(agenceService.addAgence(agence));
    }

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping("/getAgence")
    public List<AgenceDTO> retrieveAgences() {
        return agenceMapper.toDtoList(agenceService.retrieveAgence());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @GetMapping("/getAgenceById/{id}")
    public AgenceDTO retrieveAgencesById(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceMapper.toDto(agenceService.retrieveById(id));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateAgence/{id}")
    public AgenceDTO updateAgence(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
            @RequestBody Agence agence) {
        agence.setIdAgence(id);
        return agenceMapper.toDto(agenceService.updateAgence(agence));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    @DeleteMapping("/deleteAgence/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAgences(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteAgence(id);
    }
}
