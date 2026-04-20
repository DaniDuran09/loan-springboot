package mx.edu.utez.examenu4daniel.repository;

import mx.edu.utez.examenu4daniel.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Integer> {
}
