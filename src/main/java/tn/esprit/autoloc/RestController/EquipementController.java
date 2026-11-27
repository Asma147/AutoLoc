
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
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Services.IEquipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.mapper.EquipementMapper;

@Tag(name = "Equipements", description = "Gestion des équipements")
@RestController
@RequestMapping("/equipement")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipement equipementService;
    private final EquipementMapper equipementMapper;

    @Operation(summary = "Créer un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Équipement créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addEquipement")
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO addEquipement(@RequestBody Equipement equipement) {
        return equipementMapper.toDto(equipementService.addEquipement(equipement));
    }

    @Operation(summary = "Lister les équipements")
    @ApiResponse(responseCode = "200", description = "Liste des équipements")
    @GetMapping("/getEquipement")
    public Set<EquipementDTO> retrieveEquipements() {
        return equipementService.retrieveEquipement()
                .stream()
                .map(equipementMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @GetMapping("/getEquipementById/{id}")
    public EquipementDTO retrieveEquipementById(
            @Parameter(description = "Identifiant de l'équipement")
            @PathVariable Long id) {
        return equipementMapper.toDto(equipementService.retrieveById(id));
    }

    @Operation(summary = "Modifier un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement modifié"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateEquipement/{id}")
    public EquipementDTO updateEquipement(
            @PathVariable Long id,
            @RequestBody Equipement equipement) {

        equipement.setIdEquipement(id);
        return equipementMapper.toDto(equipementService.updateEquipement(equipement));
    }

    @Operation(summary = "Supprimer un équipement")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Équipement supprimé"),
            @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    @DeleteMapping("/deleteEquipement/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }
}
