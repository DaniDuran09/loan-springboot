package mx.edu.utez.examenu4daniel.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
public class User {
    /*id
    nombre
    email
    tipoUsuario (NORMAL, ADMIN)
    activo (boolean)*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String email = "NORMAL";
    private boolean active = true;
    private int totLoans = 0;

    @OneToMany(mappedBy = "Users")
    private List<Loan> loans;

}
