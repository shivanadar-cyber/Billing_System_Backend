package com.example.Billing.Service;

import com.example.Billing.Model.User;
import com.example.Billing.Repository.UserRepo;
import com.example.Billing.Role;
import com.example.Billing.dto.LoginRequestDTO;
import com.example.Billing.dto.LoginResponseDTO;
import com.example.Billing.dto.StaffRequestDTO;
import com.example.Billing.dto.StaffResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public StaffResponseDTO createStaff(StaffRequestDTO request) {

        if (userRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.STAFF)
                .active(true)
                .build();

        User savedUser = userRepo.save(user);

        return StaffResponseDTO.builder()
                .userId(savedUser.getUserId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .active(savedUser.getActive())
                .message("Staff Created Successfully")
                .build();
    }

    @Override
    public List<StaffResponseDTO> getAllStaff() {

        return userRepo.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.STAFF)
                .map(user -> StaffResponseDTO.builder()
                        .userId(user.getUserId())
                        .name(user.getName())
                        .email(user.getEmail())
                        .role(user.getRole())
                        .active(user.getActive())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public StaffResponseDTO getStaffById(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff Not Found"));

        return StaffResponseDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.getActive())
                .build();
    }

    @Override
    public StaffResponseDTO updateStaff(Long id, StaffRequestDTO request) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff Not Found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        User updatedUser = userRepo.save(user);

        return StaffResponseDTO.builder()
                .userId(updatedUser.getUserId())
                .name(updatedUser.getName())
                .email(updatedUser.getEmail())
                .role(updatedUser.getRole())
                .active(updatedUser.getActive())
                .message("Staff Updated Successfully")
                .build();
    }

    @Override
    public String deactivateStaff(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff Not Found"));

        user.setActive(false);
        userRepo.save(user);

        return "Staff Deactivated Successfully";
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request,
                                  HttpServletRequest httpRequest) {
        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));
        if (!user.getActive()) {
            throw new RuntimeException("User account is inactive");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }
        // 1. Create authentication token with user authority
        List<SimpleGrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(user.getEmail(), null, authorities);
        // 2. Set authentication in Spring Security Context
        SecurityContextHolder.getContext().setAuthentication(authentication);
        // 3. Create HTTP Session and bind custom details
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("name", user.getName());
        session.setAttribute("email", user.getEmail());
        session.setAttribute("role", user.getRole());
        // 4. CRITICAL: Store the Spring Security Context in the HTTP Session
        session.setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                SecurityContextHolder.getContext()
        );
        return LoginResponseDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.getActive())
                .message("Login Successful")
                .build();
    }
}
//    @Override
//    public StaffResponseDTO createAdmin(StaffRequestDTO request) {
//
//        if (userRepo.existsByEmail(request.getEmail())) {
//            throw new RuntimeException("Email already exists");
//        }
//
//        User admin = User.builder()
//                .name(request.getName())
//                .email(request.getEmail())
//                .password(passwordEncoder.encode(request.getPassword()))
//                .role(Role.ADMIN)
//                .active(true)
//                .build();
//
//        User saved = userRepo.save(admin);
//
//        return StaffResponseDTO.builder()
//                .userId(saved.getUserId())
//                .name(saved.getName())
//                .email(saved.getEmail())
//                .role(saved.getRole())
//                .active(saved.getActive())
//                .message("Admin Created Successfully")
//                .build();
//    }

