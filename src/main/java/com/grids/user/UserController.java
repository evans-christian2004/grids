package com.grids.user;

import com.grids.user.dto.CreateUserRequest;
import com.grids.user.dto.CreateUserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/users")
    public ResponseEntity<?> add(@Valid @RequestBody CreateUserRequest request, @AuthenticationPrincipal Jwt jwt){

        CreateUserResponse response = userService.createUser(request, jwt.getSubject(), jwt.getClaimAsString("email"));

        return ResponseEntity.status(201).body(response);
    }

//    @GetMapping("/users/{id}")
//    public ResponseEntity<?> get(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt){
//        UserEntity user = userService.getById(id);
//
//    }
}
