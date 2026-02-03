package com.example.HostelFeeManagementSystem.Service;

import com.example.HostelFeeManagementSystem.Entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student addStudentAndCreateCalendar(Student student);
    List<Student> getAll();
    void delete(Integer id);
    Optional<Student> findById(Integer id);


    List<Student> getUnpaidStudents();
    List<Student> getPaidStudents();
}
