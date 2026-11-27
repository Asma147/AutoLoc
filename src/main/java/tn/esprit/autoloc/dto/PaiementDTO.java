
package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.Entities.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementDTO(
        Long idPaiement,
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement,
        Long idContrat
) {
}
