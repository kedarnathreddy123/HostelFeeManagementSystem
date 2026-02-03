package com.example.HostelFeeManagementSystem.ServiceImplementation;


import com.example.HostelFeeManagementSystem.Entity.FeePayment;
import com.example.HostelFeeManagementSystem.Entity.Student;
import com.example.HostelFeeManagementSystem.Repository.FeePaymentRepository;
import com.example.HostelFeeManagementSystem.Service.FeePaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeePaymentServiceImpl implements FeePaymentService {

    private final FeePaymentRepository feeRepo;

    @Override
    public List<FeePayment> getCalendar(Student student) {
        return feeRepo.findByStudentOrderByYearAscMonthAsc(student);
    }

    @Override
    @Transactional
    public FeePayment markPaid(Integer feePaymentId) {
        FeePayment fp = feeRepo.findById(feePaymentId).orElseThrow();
        fp.setStatus("Paid");
        return feeRepo.save(fp);
    }
}
