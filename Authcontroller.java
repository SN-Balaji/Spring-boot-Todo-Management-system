package dev.project.spring_boot.Controller;

import dev.project.spring_boot.Service.UserService;
import dev.project.spring_boot.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class Authcontroller {
    private final UserService userService;

    @PostMapping("/register")
    ResponseEntity<String> register(@RequestBody User user){
        return new ResponseEntity<>(userService.Register(user), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    ResponseEntity<String> login(@RequestBody User user){
        return new ResponseEntity<>(userService.Login(user.getEmail(), user.getPassword()),HttpStatus.OK);
    }
}
