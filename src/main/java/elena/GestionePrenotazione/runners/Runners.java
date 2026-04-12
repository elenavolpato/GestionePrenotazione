package elena.GestionePrenotazione.runners;

import elena.GestionePrenotazione.entities.*;
import elena.GestionePrenotazione.enumerated.WorkstationType;
import elena.GestionePrenotazione.repositories.*;
import elena.GestionePrenotazione.services.ReservationsService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Slf4j
public class Runners implements CommandLineRunner {

    @Autowired private BuildingRepository buildingRepo;
    @Autowired private WorkstationRepository workstationRepo;
    @Autowired private UsersRepository usersRepo;
    @Autowired private ReservationsService reservationsService;


    @Override
    public void run(String... args) throws Exception {
        log.info("--- STARTING TEST DATA GENERATION ---");

        // 1. CREATE BUILDINGS
        Building b1 = new Building();
        b1.setName("Headquarters Rome");
        b1.setAddress("Via Roma 123");
        b1.setCity("Rome");
        buildingRepo.save(b1);

        Building b2 = new Building();
        b2.setName("Milan Tech Hub");
        b2.setAddress("Piazza Duomo 1");
        b2.setCity("Milan");
        buildingRepo.save(b2);

        // 2. CREATE USERS
        User u1 = new User();
        u1.setUsername("mrossi");
        u1.setFullName("Mario Rossi");
        u1.setEmail("mario.rossi@example.com");
        usersRepo.save(u1);

        User u2 = new User();
        u2.setUsername("v_bianchi");
        u2.setFullName("Valeria Bianchi");
        u2.setEmail("v.bianchi@example.com");
        usersRepo.save(u2);

        // 3. CREATE WORKSTATIONS
        Workstation w1 = new Workstation();
        w1.setCode("W-ROME-001");
        w1.setDescription("Quiet corner desk near window");
        w1.setType(WorkstationType.PRIVATE);
        w1.setMaxOccupants(1);
        w1.setBuilding(b1);
        workstationRepo.save(w1);

        Workstation w2 = new Workstation();
        w2.setCode("W-MILAN-001");
        w2.setDescription("Large table for team collaboration");
        w2.setType(WorkstationType.MEETING_ROOM);
        w2.setMaxOccupants(10);
        w2.setBuilding(b2);
        workstationRepo.save(w2);

        log.info("Attempting to save reservations...");

        try {
            reservationsService.saveNewReservation(LocalDate.now().plusDays(1), u1, w1);

            reservationsService.saveNewReservation(LocalDate.now().plusDays(2), u1, w2);

            // FAILURE TEST: user already booked on this day
            // reservationsService.saveNewReservation(LocalDate.now().plusDays(1), u1, w2);

        } catch (Exception e) {
            log.error("Reservation Error: {}", e.getMessage());
        }

        log.info("--- TEST DATA GENERATION COMPLETE ---");
    }
}

