package com.example.Billing.Service;

import com.example.Billing.dto.LoginRequestDTO;
import com.example.Billing.dto.LoginResponseDTO;
import com.example.Billing.dto.StaffRequestDTO;
import com.example.Billing.dto.StaffResponseDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface UserService {

    StaffResponseDTO createStaff(StaffRequestDTO request);

    List<StaffResponseDTO> getAllStaff();

    StaffResponseDTO getStaffById(Long id);

    StaffResponseDTO updateStaff(Long id, StaffRequestDTO request);

    String deactivateStaff(Long id);

    LoginResponseDTO login(LoginRequestDTO request,
                           HttpServletRequest httpRequest);
//    StaffResponseDTO createAdmin(StaffRequestDTO request);
}
