package com.example.HostelFeeManagementSystem.ServiceImplementation;

import com.example.HostelFeeManagementSystem.Entity.Admin;
import com.example.HostelFeeManagementSystem.Repository.AdminRepository;
import com.example.HostelFeeManagementSystem.Service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
    private  final AdminRepository repo;
    @Override
    public Optional<Admin> login(String username, String password) {
        return repo.findByUsernameAndPassword(username.trim(), password.trim());
    }
}
