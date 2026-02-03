package com.example.HostelFeeManagementSystem.Controller;


import com.example.HostelFeeManagementSystem.Entity.Admin;
import com.example.HostelFeeManagementSystem.Entity.FeePayment;
import com.example.HostelFeeManagementSystem.Entity.Student;
import com.example.HostelFeeManagementSystem.Service.AdminService;
import com.example.HostelFeeManagementSystem.Service.FeePaymentService;
import com.example.HostelFeeManagementSystem.Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class AdminController {
    private  AdminService adminService;
    private  StudentService studentService;
    private  FeePaymentService feeService;


    public AdminController(AdminService adminService, StudentService studentService, FeePaymentService feeService) {
        this.adminService = adminService;
        this.studentService = studentService;
        this.feeService = feeService;
    }

    // ---------------- Login ----------------
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        Optional<Admin> admin = adminService.login(username, password);
        Map<String, Object> response = new HashMap<>();

        if (admin.isPresent()) {
            response.put("success", true);
            response.put("admin", admin.get());
        } else {
            response.put("success", false);
            response.put("message", "Invalid credentials");
        }

        return response;
    }

    // ---------------- Students ----------------
    // Get all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAll();
    }

    // Add a new student
    @PostMapping("/students")
    public Map<String, Object> addStudent(@RequestBody Student student) {
        Map<String, Object> response = new HashMap<>();
        try {
            Student saved = studentService.addStudentAndCreateCalendar(student);
            response.put("success", true);
            response.put("student", saved);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
        }
        return response;
    }

    // Delete student
    @DeleteMapping("/students/{id}")
    public Map<String, Object> deleteStudent(@PathVariable Integer id) {
        studentService.delete(id);
        return Map.of("success", true);
    }

    // ---------------- Fee Calendar ----------------
    // Get student calendar
    @GetMapping("/students/{id}/calendar")
    public List<FeePayment> getStudentCalendar(@PathVariable Integer id) {
        Student student = studentService.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return feeService.getCalendar(student);
    }

    // Mark fee as paid
    @PostMapping("/fee/{feeId}/paid")
    public FeePayment markFeePaid(@PathVariable Integer feeId) {
        return feeService.markPaid(feeId);
    }


    @GetMapping("/students/unpaid")
    public List<Student> getUnpaidStudents() {
        return studentService.getUnpaidStudents();
    }

    @GetMapping("/students/paid")
    public List<Student> getPaidStudents() {
        return studentService.getPaidStudents();
    }


}
