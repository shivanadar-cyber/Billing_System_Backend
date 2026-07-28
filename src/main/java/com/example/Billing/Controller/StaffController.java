package com.example.Billing.Controller;

import com.example.Billing.Service.UserService;
import com.example.Billing.dto.StaffRequestDTO;
import com.example.Billing.dto.StaffResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class StaffController {

    private final UserService userService;

    // Create Staff
    @PostMapping
    public StaffResponseDTO createStaff(@RequestBody StaffRequestDTO request) {
        return userService.createStaff(request);
    }

    // Get All Staff
    @GetMapping
    public List<StaffResponseDTO> getAllStaff() {
        return userService.getAllStaff();
    }

    // Get Staff By ID
    @GetMapping("/{id}")
    public StaffResponseDTO getStaffById(@PathVariable Long id) {
        return userService.getStaffById(id);
    }

    // Update Staff
    @PutMapping("/{id}")
    public StaffResponseDTO updateStaff(@PathVariable Long id,
                                        @RequestBody StaffRequestDTO request) {
        return userService.updateStaff(id, request);
    }

    // Deactivate Staff
    @DeleteMapping("/{id}")
    public String deactivateStaff(@PathVariable Long id) {
        return userService.deactivateStaff(id);
    }
}
