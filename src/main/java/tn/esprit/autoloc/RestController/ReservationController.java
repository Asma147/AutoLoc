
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

import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Services.IReservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;

@Tag(name = "Reservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservation reservationService;
    private final ReservationMapper reservationMapper;

    @Operation(summary = "Créer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/addReservation")
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO addReservation(@RequestBody Reservation reservation) {
        return reservationMapper.toDto(
                reservationService.addReservation(reservation));
    }

    @Operation(summary = "Lister les réservations")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    @GetMapping("/getReservation")
    public Set<ReservationDTO> retrieveReservations() {
        return reservationService.retrieveReservation()
                .stream()
                .map(reservationMapper::toDto)
                .collect(Collectors.toSet());
    }

    @Operation(summary = "Consulter une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @GetMapping("/getReservationById/{id}")
    public ReservationDTO retrieveReservationById(
            @Parameter(description = "Identifiant de la réservation")
            @PathVariable Long id) {
        return reservationMapper.toDto(reservationService.retrieveById(id));
    }

    @Operation(summary = "Modifier une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation modifiée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/updateReservation/{id}")
    public ReservationDTO updateReservation(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {

        reservation.setIdReservation(id);
        return reservationMapper.toDto(
                reservationService.updateReservation(reservation));
    }

    @Operation(summary = "Supprimer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Réservation supprimée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @DeleteMapping("/deleteReservation/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }
}
