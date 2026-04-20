package mx.edu.utez.examenu4daniel.controller;

import mx.edu.utez.examenu4daniel.model.Loan;
import mx.edu.utez.examenu4daniel.repository.LoanRepository;
import mx.edu.utez.examenu4daniel.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {
    @Autowired
    private LoanService service;

    @Autowired
    private LoanRepository repository;

    @PostMapping
    public Loan request(@RequestBody Integer loanId, @RequestBody Integer userId,@RequestBody Integer equipmentId){
        return service.requestLoan(loanId,userId,equipmentId);
    }

    @PostMapping
    public Loan approve(@RequestBody Integer loanId){
        return service.approve(loanId);
    }

    @PostMapping
    public Loan returnLoan(Integer loanId){
        return service.returnLoan(loanId);
    }

    @PostMapping
    public Loan rejectLoan(Integer loanId){
        return service.rejectLoan(loanId);
    }

    //quí no vi necesario conectarlo con la capa service , lo hice direccto con repository
    @GetMapping
    public List<Loan> findByName(String name){
        //no pude ff
        return null;
    }

}
