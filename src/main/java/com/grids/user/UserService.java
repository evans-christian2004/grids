package com.grids.user;

import com.grids.user.dto.CreateUserRequest;
import com.grids.user.dto.CreateUserResponse;
import com.grids.user.exception.RequestEmailMismatchException;
import com.grids.user.exception.UserExistsException;
import com.grids.user.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public CreateUserResponse createUser(CreateUserRequest request, String authID, String email) {
        boolean usernameExists = userRepository.existsByUsername(request.username());

        if (usernameExists) {
            throw new UserExistsException("Username already exist");
        }

        if (email.equals(request.email())) {
            throw new RequestEmailMismatchException("The Email in the request and the token email are not the same");
        }

        UserEntity createdUser = userMapper.toEntity(request);
        Instant createTime = Instant.now();
        createdUser.setCreatedAt(createTime);
        createdUser.setAuthProviderID(authID);
        createdUser.setVerified(false);
        createdUser.setUpdatedAt(createTime);
        userRepository.save(createdUser);

        return userMapper.toCreateResponse(createdUser);
    }

    public UserEntity getById(UUID request) {
        Optional<UserEntity> user = userRepository.findById(request);

        return user.orElseThrow(() -> new UserNotFoundException("User not found"));
    }
}
