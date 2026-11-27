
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

import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.Services.IEmploye;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;

@Tag(name = "Employes", description = "Gestion des employés")
@RestController
@RequestMapping("/employe")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmploye employeService;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Créer un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employé créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addEmploye")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO addEmploye(@RequestBody Employe employe) {
        return employeMapper.toDto(employeService.addEmploye(employe));
    }

    @Operation(summary = "Lister les employés")
    @ApiResponse(responseCode = "200", description = "Liste des employés")
    @GetMapping("/getEmploye")
    public Set<EmployeDTO> retrieveEmployes() {
        return employeService.retrieveEmploye()
                .stream()
                .map(employeMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé trouvé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @GetMapping("/getEmployeById/{id}")
    public EmployeDTO retrieveEmployeById(
            @Parameter(description = "Identifiant de l'employé")
            @PathVariable Long id) {
        return employeMapper.toDto(employeService.retrieveById(id));
    }

    @Operation(summary = "Modifier un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé modifié"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateEmploye/{id}")
    public EmployeDTO updateEmploye(
            @Parameter(description = "Identifiant de l'employé")
            @PathVariable Long id,
            @RequestBody Employe employe) {

        employe.setIdEmploye(id);
        return employeMapper.toDto(employeService.updateEmploye(employe));
    }

    @Operation(summary = "Supprimer un employé")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Employé supprimé"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @DeleteMapping("/deleteEmploye/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmploye(@PathVariable Long id) {
        employeService.deleteEmploye(id);
    }

    @Operation(summary = "Affecter un employé à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé affecté"),
            @ApiResponse(responseCode = "400", description = "Employé déjà affecté"),
            @ApiResponse(responseCode = "404", description = "Employé ou agence introuvable")
    })
    @PutMapping("/affecterEmploye/{idEmploye}/{idAgence}")
    public EmployeDTO affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return employeMapper.toDto(
                employeService.affecterEmploye(idEmploye, idAgence));
    }

    @Operation(summary = "Désaffecter un employé de son agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé désaffecté"),
            @ApiResponse(responseCode = "404", description = "Employé introuvable")
    })
    @PutMapping("/desaffecterEmploye/{idEmploye}")
    public EmployeDTO desaffecterEmploye(
            @PathVariable Long idEmploye) {

        return employeMapper.toDto(
                employeService.desaffecterEmploye(idEmploye));
    }
}
