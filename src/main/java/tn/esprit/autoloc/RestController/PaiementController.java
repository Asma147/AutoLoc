
package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Set;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.Services.IPaiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.mapper.PaiementMapper;

@Tag(name = "Paiements", description = "Consultation des paiements (lecture seule, créés via le contrat)")
@RestController
@RequestMapping("/paiement")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiement paiementService;
    private final PaiementMapper paiementMapper;

    @Operation(summary = "Lister les paiements")
    @ApiResponse(responseCode = "200", description = "Liste des paiements")
    @GetMapping("/getPaiement")
    public Set<PaiementDTO> retrievePaiements() {
        return paiementService.retrievePaiement()
                .stream()
                .map(paiementMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter un paiement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement trouvé"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    })
    @GetMapping("/getPaiementById/{id}")
    public PaiementDTO retrievePaiementById(
            @Parameter(description = "Identifiant du paiement")
            @PathVariable Long id) {
        return paiementMapper.toDto(paiementService.retrieveById(id));
    }
}
