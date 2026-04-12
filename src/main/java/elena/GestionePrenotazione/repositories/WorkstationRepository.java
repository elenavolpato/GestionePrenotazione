package elena.GestionePrenotazione.repositories;

import elena.GestionePrenotazione.entities.Workstation;
import elena.GestionePrenotazione.enumerated.WorkstationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkstationRepository extends JpaRepository<Workstation, String> {
    List<Workstation> findByTypeAndBuildingCity(WorkstationType type, String city);
    boolean existsByCode(String code);
}
