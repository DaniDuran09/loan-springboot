package mx.edu.utez.examenu4daniel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Loans")
@Getter
@Setter
@NoArgsConstructor
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Date requestDate;
    private Date returnDate;
    private String state;

    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

    @ManyToOne
    @JoinColumn(name = "equipmentId")
    private Equipment equipment;
    /*
     Prestamo
    id
    fechaSolicitud
    fechaDevolucion
    usuario (ManyToOne)
    equipo (ManyToOne)
    estado (SOLICITADO, APROBADO, RECHAZADO, DEVUELTO)
     */
}
