
package com.cityvibe.service;

import java.security.Principal;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import com.cityvibe.dto.LoginRequest;
import com.cityvibe.dto.RegisterRequest;
import com.cityvibe.entity.User;
import com.cityvibe.exception.DuplicateResourceException;
import com.cityvibe.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;

    // REGISTER
    public Map<String, String> register(RegisterRequest r) {

        if (users.existsByEmail(r.email())) {
            throw new DuplicateResourceException(
                    "Email already registered");
        }

        User user = new User();

        user.setFullName(r.fullName());
        user.setEmail(r.email());
        user.setPhone(r.phone());
        user.setPasswordHash(encoder.encode(r.password()));

        users.save(user);

        return Map.of("message", "Registered");
    }

    // LOGIN
    public Map<String, String> login(
            LoginRequest r,
            HttpServletRequest req,
            HttpServletResponse res) {

        var auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        r.email(),
                        r.password()));

        SecurityContext context =
                SecurityContextHolder.createEmptyContext();

        context.setAuthentication(auth);

        SecurityContextHolder.setContext(context);

        req.getSession();
        req.changeSessionId();

        new HttpSessionSecurityContextRepository()
                .saveContext(context, req, res);

        return Map.of(
                "message", "Logged in",
                "email", auth.getName());
    }

    // GET CURRENT USER
    public Map<String, String> getCurrentUser(Principal principal) {

        return Map.of("email", principal.getName());
    }
}
