package elena.GestionePrenotazione.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="buildings")
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;
    @Column
    private String address;
    @Column
    private String city;


}
