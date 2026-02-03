package com.example.HostelFeeManagementSystem.Service;

import com.example.HostelFeeManagementSystem.Entity.FeePayment;
import com.example.HostelFeeManagementSystem.Entity.Student;

import java.util.List;

public interface FeePaymentService {
    List<FeePayment> getCalendar(Student student);
    FeePayment markPaid(Integer feePaymentId);
}
