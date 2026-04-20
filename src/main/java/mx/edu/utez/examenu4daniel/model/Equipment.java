package mx.edu.utez.examenu4daniel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Equipments")
@Getter
@Setter
@NoArgsConstructor
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String type;
    private boolean available;

    @OneToMany(mappedBy = "Equipments")
    private List<Loan> loans;
    /*
    Equipo
    id
    nombre
    tipo (LAPTOP, PROYECTOR, TABLET, etc.)
    disponible (boolean)
    */
}
