package com.example.HostelFeeManagementSystem.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="fee_payment", uniqueConstraints = @UniqueConstraint(columnNames = {"student_id","month","year"}))
@Data
public class FeePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    @JoinColumn(name="student_id")
    @JsonBackReference
    private Student student;

    @Column(nullable=false)
    private Integer month;

    @Column(nullable=false)
    private Integer year;

    @Column(nullable=false)
    private String status = "Not Paid";
}