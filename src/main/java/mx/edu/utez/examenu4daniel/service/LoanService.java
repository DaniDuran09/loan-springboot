package mx.edu.utez.examenu4daniel.service;


import mx.edu.utez.examenu4daniel.model.Equipment;
import mx.edu.utez.examenu4daniel.model.Loan;
import mx.edu.utez.examenu4daniel.model.User;
import mx.edu.utez.examenu4daniel.repository.EquipmentRepository;
import mx.edu.utez.examenu4daniel.repository.LoanRepository;
import mx.edu.utez.examenu4daniel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;



    public Loan requestLoan(Integer loanId, Integer userId, Integer equipmentId){

        User user = userRepository.findById(userId).orElseThrow();
        Equipment equipment = equipmentRepository.findById(equipmentId).orElseThrow();
        Loan loan = new Loan();
        try {

            if(!user.isActive()){
                throw new RuntimeException("The user is not active");
            }

            if(!equipment.isAvailable()){
                throw new RuntimeException("The equipment is not available");
            }

            if(user.getTotLoans() > 2){
                throw new RuntimeException("The user have more than 2 loans");
            }

            loan.setUser(user);
            loan.setEquipment(equipment);
            loan.setRequestDate(new Date());
            loan.setState("REQUESTED");

            return loanRepository.save(loan);
        }catch (RuntimeException e){
            loan.setState("REJECTED");
            return loanRepository.save(loan);
        }

    }

    public Loan approve(Integer loanId){
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        Equipment equipment = equipmentRepository.findById(loan.getEquipment().getId()).orElseThrow();
            if(loan.getState().equals("REQUESTED")){
                loan.setState("APPROVED");
                equipment.setAvailable(false);
            }else {
                throw new RuntimeException("The state of the loan is not requested");
            }
            equipmentRepository.save(equipment);
            return loanRepository.save(loan);
    }

    public Loan returnLoan(Integer loanId){
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        Equipment equipment = equipmentRepository.findById(loan.getEquipment().getId()).orElseThrow();

        loan.setRequestDate(new Date());
        equipment.setAvailable(true);

        equipmentRepository.save(equipment);
        return loanRepository.save(loan);
    }

    public Loan rejectLoan(Integer loanId){
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        if(!loan.getState().equals("REQUESTED")){
            throw new RuntimeException("The loan is not in request state");
        }
        loan.setState("REJECTED");
        return loanRepository.save(loan);
    }
}
