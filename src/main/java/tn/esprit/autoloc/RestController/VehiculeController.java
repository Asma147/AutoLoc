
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

import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;

@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/vehicule")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehicule vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addVehicule")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeMapper.toDto(vehiculeService.addVehicule(vehicule));
    }

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping("/getVehicule")
    public Set<VehiculeDTO> retrieveVehicules() {
        return vehiculeService.retrieveVehicule()
                .stream()
                .map(vehiculeMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/getVehiculeById/{id}")
    public VehiculeDTO retrieveVehiculeById(
            @Parameter(description = "Identifiant du véhicule")
            @PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.retrieveById(id));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateVehicule/{id}")
    public VehiculeDTO updateVehicule(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {

        vehicule.setIdVehicule(id);
        return vehiculeMapper.toDto(vehiculeService.updateVehicule(vehicule));
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @DeleteMapping("/deleteVehicule/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Rattacher un véhicule à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule rattaché à l'agence"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    })
    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public VehiculeDTO affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeMapper.toDto(
                vehiculeService.affecterVehicule(idVehicule, idAgence));
    }

    @Operation(summary = "Installer un équipement sur un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement installé"),
            @ApiResponse(responseCode = "400", description = "Équipement déjà installé sur ce véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public VehiculeDTO affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeMapper.toDto(
                vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré"),
            @ApiResponse(responseCode = "400", description = "Équipement non installé sur ce véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeMapper.toDto(
                vehiculeService.desaffecterEquipement(idVehicule, idEquipement));
    }
}
