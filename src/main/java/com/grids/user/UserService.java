package com.grids.user;

import com.grids.user.dto.CreateUserRequest;
import com.grids.user.dto.CreateUserResponse;
import com.grids.user.exception.UserExistsException;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public CreateUserResponse createUser(CreateUserRequest request) {
        boolean emailExists = userRepository.existsByEmail(request.email());
        boolean usernameExists = userRepository.existsByUsername(request.username());

        if (usernameExists || emailExists) {
            throw new UserExistsException("Username and/or email already exist");
        }

        UserEntity createdUser = userMapper.toEntity(request);
        Instant createTime = Instant.now();
        createdUser.setCreatedAt(createTime);
        createdUser.setVerified(false);
        createdUser.setUpdatedAt(createTime);
        userRepository.save(createdUser);

        return userMapper.toCreateResponse(createdUser);
    }
}
