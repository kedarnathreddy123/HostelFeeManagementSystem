package com.example.HostelFeeManagementSystem.Service;

import com.example.HostelFeeManagementSystem.Entity.Admin;

import java.util.Optional;

public interface AdminService {
    Optional<Admin> login(String username, String password);
}
