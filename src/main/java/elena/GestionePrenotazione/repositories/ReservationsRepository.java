package elena.GestionePrenotazione.repositories;

import elena.GestionePrenotazione.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationsRepository extends JpaRepository<Reservation, Long> {
    // find all reservations for a specific user (useful for the "multiple bookings in progress" rule)
    List<Reservation> findByUser(User user);

    // check if a workstation is already booked - if empty, the station is free
    Optional<Reservation> findByWorkstationAndReservationDate(Workstation workstation, LocalDate date);

    // check if a user already has a booking for a specific date
    boolean existsByUserAndReservationDate (User user, LocalDate date);
}