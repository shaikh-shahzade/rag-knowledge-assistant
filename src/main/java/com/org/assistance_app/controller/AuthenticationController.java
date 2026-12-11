package com.org.assistance_app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.assistance_app.dto.UserDetail;
import com.org.assistance_app.dto.UserDto;
import com.org.assistance_app.entity.User;
import com.org.assistance_app.repository.UserRepository;
import com.org.assistance_app.serviceImpl.JwtService;
import com.org.assistance_app.serviceImpl.UserDetailService;
import com.org.assistance_app.serviceImpl.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final UserService userService;

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody UserDto loginRequest) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loginRequest.username(),
                loginRequest.password());
        Authentication authenticated = authenticationManager.authenticate(authentication);
        User user = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(new UserDetail(user));
        var response = new LoginResponse(token,
                new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getRole() , null));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(
            @Valid @RequestBody UserDto registerUserRequest) {
        UserDto userDto = userService.registerUser(registerUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);

    }

}

record LoginResponse(
        String accessToken,
        UserDto user
) {
}