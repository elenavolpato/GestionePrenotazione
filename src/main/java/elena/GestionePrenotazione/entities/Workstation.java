package elena.GestionePrenotazione.entities;


import elena.GestionePrenotazione.enumerated.WorkstationType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="workstations")
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Workstation {
    @Id
    private String code;

    @Column(name="type")
    @Enumerated(EnumType.STRING)
    private WorkstationType type;

    @Column(name="max_occupants")
    private int maxOccupants;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;
}
