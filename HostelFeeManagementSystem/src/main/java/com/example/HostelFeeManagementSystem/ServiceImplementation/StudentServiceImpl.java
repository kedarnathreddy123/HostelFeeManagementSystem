package com.example.HostelFeeManagementSystem.ServiceImplementation;

import com.example.HostelFeeManagementSystem.Entity.FeePayment;
import com.example.HostelFeeManagementSystem.Entity.Student;
import com.example.HostelFeeManagementSystem.Repository.FeePaymentRepository;
import com.example.HostelFeeManagementSystem.Repository.StudentRepository;
import com.example.HostelFeeManagementSystem.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepo;
    private final FeePaymentRepository feeRepo;

    @Override
    public Student addStudentAndCreateCalendar(Student student) {
        if (student.getAdharNumber() == null || student.getAdharNumber().isBlank())
            throw new IllegalArgumentException("Aadhaar required");
        if (studentRepo.existsByAdharNumber(student.getAdharNumber()))
            throw new IllegalArgumentException("Aadhaar already exists");


        Student saved = studentRepo.save(student);
        int start = Math.max(1, Math.min(12, saved.getJoinMonth()));
        int year = saved.getJoinYear();

        for (int m = start; m <= 12; m++) {
            FeePayment fp = new FeePayment();
            fp.setStudent(saved);
            fp.setMonth(m);
            fp.setYear(year);
            fp.setStatus("Not Paid");
            feeRepo.save(fp);
        }
        return saved;
    }

    @Override
    public List<Student> getAll() {
        return studentRepo.findAll();
    }

    @Override
    public void delete(Integer id) {
        studentRepo.deleteById(id);
    }

    @Override
    public Optional<Student> findById(Integer id) {
        return studentRepo.findById(id);
    }

    @Override
    public List<Student> getUnpaidStudents() {
        return feeRepo.findStudentsWithUnpaidFees();
    }

    @Override
    public List<Student> getPaidStudents() {
        return feeRepo.findStudentsWithAllFeesPaid();
    }

}
