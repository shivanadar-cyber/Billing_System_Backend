package com.example.Billing.Security;

import com.example.Billing.Role;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        // User not logged in
        if (session == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Please Login First");
            return false;
        }

        Role role = (Role) session.getAttribute("role");

        // Session exists but role is missing
        if (role == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid Session");
            return false;
        }

        String uri = request.getRequestURI();

        // Admin APIs
        if (uri.startsWith("/api/admin")) {

            if (role != Role.ADMIN) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                        "Only Admin Can Access");
                return false;
            }
        }

        // Staff APIs
        if (uri.startsWith("/api/staff")) {

            if (!(role == Role.ADMIN || role == Role.STAFF)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                        "Access Denied");
                return false;
            }
        }

        return true;
    }
}
