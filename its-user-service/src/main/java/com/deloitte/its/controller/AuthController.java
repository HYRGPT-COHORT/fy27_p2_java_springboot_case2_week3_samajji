
package com.deloitte.its.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.deloitte.its.dto.LoginUserRequestDTO;
import com.deloitte.its.dto.LoginUserResponseDTO;
import com.deloitte.its.dto.RegisterUserRequestDTO;
import com.deloitte.its.dto.RegisterUserResponseDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.exception.UserNotFoundException;
import com.deloitte.its.service.UserService;

import java.util.Locale;

/**
 * REST controller for authentication endpoints.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final UserService userservice;
    private final MessageSource messageSource;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(UserService userservice, MessageSource messageSource) {
        this.userservice = userservice;
        this.messageSource = messageSource;
    }

    /**
     * Login user with email and password.
     * @param loginUser login credentials
     * @return login response with user details
     */
    @PostMapping("/login")
    public ResponseEntity<LoginUserResponseDTO> loginUser(@Valid @RequestBody LoginUserRequestDTO loginUser) {
        log.info("Login attempt for email: {}", loginUser.getEmail());
        LoginUserResponseDTO responseDTO = new LoginUserResponseDTO();

        User user;
        try {
            user = userservice.getUserByEmail(loginUser.getEmail());
        } catch (UserNotFoundException e) {
            log.warn("Login failed: user not found for email: {}", loginUser.getEmail());
            // deliberately generic — do not reveal that the email is unregistered
            String message = messageSource.getMessage("error.invalid.credentials", null, "Invalid email or password.", Locale.getDefault());
            responseDTO.setMessage(message);
            return new ResponseEntity<>(responseDTO, HttpStatus.UNAUTHORIZED);
        }

        if (!encoder.matches(loginUser.getPassword(), user.getPassword())) {
            String message = messageSource.getMessage("error.invalid.credentials", null, "Invalid email or password.", Locale.getDefault());
            responseDTO.setMessage(message);
            return new ResponseEntity<>(responseDTO, HttpStatus.UNAUTHORIZED);
        }

        user.setPassword(null);   // never send the hash back to the client
        responseDTO.setUser(user);
        responseDTO.setMessage("You are verified successfully.");
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDTO> registerUser(@Valid @RequestBody RegisterUserRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));   // hash, don't store raw
        user.setGender(request.getGender());
        user.setRole(request.getRole());

        userservice.addUser(user);   // duplicate email now → 409 via handler

        RegisterUserResponseDTO responseDTO = new RegisterUserResponseDTO();
        responseDTO.setName(request.getName());
        responseDTO.setEmail(request.getEmail());
        responseDTO.setGender(request.getGender());
        responseDTO.setMessage("Registered successfully.");
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }
}

