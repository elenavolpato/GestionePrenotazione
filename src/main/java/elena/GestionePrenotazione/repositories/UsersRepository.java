package elena.GestionePrenotazione.repositories;

import elena.GestionePrenotazione.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<User, Long> {
    // verify if username already exists
    boolean existsUserByUsername(String user);

    // verify if email is already in use
    boolean existsUserByEmail(String user);
}
