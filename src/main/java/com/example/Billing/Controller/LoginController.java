package com.example.Billing.Controller;

import com.example.Billing.Service.UserService;
import com.example.Billing.dto.LoginRequestDTO;
import com.example.Billing.dto.LoginResponseDTO;
import com.example.Billing.dto.StaffRequestDTO;
import com.example.Billing.dto.StaffResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request,
                                  HttpServletRequest httpRequest) {

        return userService.login(request, httpRequest);
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        return "Logout Successful";
    }
}
//    @PostMapping("/create-admin")
//    public StaffResponseDTO createAdmin(@RequestBody StaffRequestDTO request) {
//        return userService.createAdmin(request);
//    }

