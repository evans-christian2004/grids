package com.grids.user;

import com.grids.user.dto.CreateUserRequest;
import com.grids.user.dto.CreateUserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/users")
    public ResponseEntity<?> add(@Valid @RequestBody CreateUserRequest request){
            CreateUserResponse response = userService.createUser(request);

            return ResponseEntity.status(201).body(response);
    }
}
