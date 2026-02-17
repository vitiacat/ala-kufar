package ru.vitiacat.alakufar.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.vitiacat.alakufar.dto.UserRegistrationDto;
import ru.vitiacat.alakufar.services.UsersService;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
class UsersController {
    public final UsersService usersService;

    @PostMapping("/register")
    public void register(@RequestBody @Valid UserRegistrationDto body) {
        this.usersService.register(body);
    }
}
