package com.example.HostelFeeManagementSystem.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "student", uniqueConstraints = {@UniqueConstraint(columnNames = {"adhar_number"})})
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false)
    private String name;

    @Column(name="phone_number", nullable=false)
    private String phoneNumber;

    @Column(nullable=false)
    private String state;

    @Column(name="adhar_number", nullable=false, unique=true)
    private String adharNumber;




    @Column(name="join_month", nullable=false)
    private Integer joinMonth;

    @Column(name="join_year", nullable=false)
    private Integer joinYear;

    @OneToMany(mappedBy="student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<FeePayment> feePayments;
}