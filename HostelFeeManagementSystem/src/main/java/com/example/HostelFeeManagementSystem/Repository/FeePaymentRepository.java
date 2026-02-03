package com.example.HostelFeeManagementSystem.Repository;

import com.example.HostelFeeManagementSystem.Entity.FeePayment;
import com.example.HostelFeeManagementSystem.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FeePaymentRepository extends JpaRepository<FeePayment, Integer> {
    List<FeePayment> findByStudentOrderByYearAscMonthAsc(Student student);

    @Query("SELECT DISTINCT f.student FROM FeePayment f WHERE f.status = 'Not Paid'")
    List<Student> findStudentsWithUnpaidFees();

    @Query("SELECT s FROM Student s WHERE NOT EXISTS " +
            "(SELECT f FROM FeePayment f WHERE f.student = s AND f.status = 'Not Paid')")
    List<Student> findStudentsWithAllFeesPaid();
}
