package com.example.Billing.dto;

import com.example.Billing.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffResponseDTO {

    private Long userId;

    private String name;

    private String email;

    private Role role;

    private Boolean active;

    private String message;
}
