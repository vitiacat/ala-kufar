package ru.vitiacat.alakufar.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.vitiacat.alakufar.components.JwtCore;
import ru.vitiacat.alakufar.dto.ErrorResponse;
import ru.vitiacat.alakufar.dto.UserLoginDto;
import ru.vitiacat.alakufar.dto.UserRegistrationDto;
import ru.vitiacat.alakufar.dto.UserResponse;
import ru.vitiacat.alakufar.entities.User;
import ru.vitiacat.alakufar.services.UsersService;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
class UsersController {
    private final AuthenticationManager authenticationManager;
    public final UsersService usersService;
    public final JwtCore jwtCore;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid UserRegistrationDto body) {
        this.usersService.register(body);
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(body.getEmail(), body.getPassword()));
        ResponseCookie cookie = this.jwtCore.generateJwtCookie(authentication);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid UserLoginDto body) {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(body.getEmail(), body.getPassword()));
            ResponseCookie cookie = this.jwtCore.generateJwtCookie(authentication);
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .build();
        } catch (BadCredentialsException e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null));
        }
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public UserResponse getUser(@AuthenticationPrincipal User user) {
        return UserResponse.fromWithItems(usersService.getById(user.getId()));
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable UUID id) {
        return UserResponse.fromWithItems(usersService.getById(id));
    }
}
