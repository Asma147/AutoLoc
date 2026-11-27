
package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        BigDecimal tarifJournalier,
        CategorieVehicule categorie,
        StatutVehicule statut,
        Long idAgence,
        List<Long> idEquipements
) {
}
