package elena.GestionePrenotazione.services;

import elena.GestionePrenotazione.entities.Reservation;
import elena.GestionePrenotazione.entities.User;
import elena.GestionePrenotazione.entities.Workstation;
import elena.GestionePrenotazione.repositories.ReservationsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Slf4j
public class ReservationsService {
    private ReservationsRepository reservationsRepository;

    @Autowired
    public void ReservationRepository(ReservationsRepository reservationsRepository){
        this.reservationsRepository = reservationsRepository;
    }

    public void saveNewReservation(LocalDate date, User user, Workstation workstation) {
        // check if user already has a reservation for this date
        if(reservationsRepository.existsByUserAndReservationDate(user, date)) {
            log.error("User {} already has a booking on {}", user.getUsername(), date);
            throw new RuntimeException("Error: You already have a reservation for this date!");
        }
        if (reservationsRepository.findByWorkstationAndReservationDate(workstation, date).isPresent()) {
            log.error("Workstation {} is already occupied on {}", workstation.getCode(), date);
            throw new RuntimeException("Error: This workstation is already booked by someone else!");
        }

        Reservation newReservation = new Reservation();
        newReservation.setReservationDate(date);
        newReservation.setUser(user);
        newReservation.setWorkstation(workstation);

        reservationsRepository.save(newReservation);
        log.info("Reservation succesfully saved for user {} at workstation {} for date {}.",user.getUsername(), workstation.getCode(), date);
    }


}
