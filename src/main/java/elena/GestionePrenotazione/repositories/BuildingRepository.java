package elena.GestionePrenotazione.repositories;

import elena.GestionePrenotazione.entities.Building;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BuildingRepository extends JpaRepository<Building, Long> {
    boolean existsByCity(String city);
    boolean existsByNameAndAddress (String name, String address);
    List<Building> findBuildingByCity(String city);
}
