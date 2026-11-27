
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

import tn.esprit.autoloc.Entities.Maintenance;
import tn.esprit.autoloc.Services.IMaintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;

@Tag(name = "Maintenances", description = "Gestion des maintenances de véhicules")
@RestController
@RequestMapping("/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenance maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    @Operation(summary = "Créer une maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Maintenance créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addMaintenance")
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDTO addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceMapper.toDto(
                maintenanceService.addMaintenance(maintenance));
    }

    @Operation(summary = "Lister les maintenances")
    @ApiResponse(responseCode = "200", description = "Liste des maintenances")
    @GetMapping("/getMaintenance")
    public Set<MaintenanceDTO> retrieveMaintenances() {
        return maintenanceService.retrieveMaintenance()
                .stream()
                .map(maintenanceMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter une maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance trouvée"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @GetMapping("/getMaintenanceById/{id}")
    public MaintenanceDTO retrieveMaintenanceById(
            @Parameter(description = "Identifiant de la maintenance")
            @PathVariable Long id) {
        return maintenanceMapper.toDto(maintenanceService.retrieveById(id));
    }

    @Operation(summary = "Modifier une maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance modifiée"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateMaintenance/{id}")
    public MaintenanceDTO updateMaintenance(
            @PathVariable Long id,
            @RequestBody Maintenance maintenance) {

        maintenance.setIdMaintenance(id);
        return maintenanceMapper.toDto(
                maintenanceService.updateMaintenance(maintenance));
    }

    @Operation(summary = "Supprimer une maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Maintenance supprimée"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @DeleteMapping("/deleteMaintenance/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }
}
