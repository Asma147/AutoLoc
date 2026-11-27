package tn.esprit.autoloc.Services;

import jakarta.transaction.Transactional;
import tn.esprit.autoloc.Entities.Employe;
import java.util.Set;

public interface IEmploye {
    Employe addEmploye(Employe employe);
    void deleteEmploye(long id);
    Set<Employe> retrieveEmploye();
    Employe retrieveById(long id);
    Employe updateEmploye(Employe employe);
    Employe affecterEmploye(Long idEmploye, Long idAgence);   // orthographe corrigée
    Employe desaffecterEmploye(Long idEmploye);
}