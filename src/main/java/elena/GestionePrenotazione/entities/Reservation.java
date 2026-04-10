package elena.GestionePrenotazione.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name="reservations", uniqueConstraints = {
    // Constraint 1: A workstation cannot be booked twice on the same day
        @UniqueConstraint(columnNames = {"workstation_id", "reservation_date"}),
    // Constraint 2: A user cannot book two different workstations on the same day
        @UniqueConstraint(columnNames = {"user_id", "reservation_date"})
})
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="reservation_date", nullable = false)
    private LocalDate reservationDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User userId;

    @ManyToOne
    @JoinColumn(name = "workstation_id", nullable = false)
    private Workstation workstation;

}
