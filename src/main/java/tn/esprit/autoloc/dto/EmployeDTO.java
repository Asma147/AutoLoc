
package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.Entities.RoleEmploye;

public record EmployeDTO(
        Long idEmploye,
        String nom,
        String prenom,
        RoleEmploye role,
        Long idAgence
) {
}
