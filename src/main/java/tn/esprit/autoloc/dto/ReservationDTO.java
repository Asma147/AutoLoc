
package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.Entities.StatutReservation;
import java.time.LocalDate;

public record ReservationDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long idClient,
        Long idVehicule,
        Long idContrat
) {
}
