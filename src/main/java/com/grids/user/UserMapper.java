package com.grids.user;

import com.grids.user.dto.CreateUserRequest;
import com.grids.user.dto.CreateUserResponse;
import com.grids.user.dto.PrivateGetUserResponse;
import com.grids.user.dto.PublicGetUserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity toEntity(CreateUserRequest request) {
        UserEntity user = new UserEntity();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setUsername(request.username());
        user.setDisplayName(request.displayName());

        return user;
    }

    public CreateUserResponse toCreateResponse(UserEntity entity){
        return new CreateUserResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getDisplayName(),
                entity.getCreatedAt()
        );
    }

    public PublicGetUserResponse toPublicGetResponse(UserEntity entity){
        return new PublicGetUserResponse(
                entity.getId(),
                entity.getName(),
                entity.getUsername(),
                entity.getDisplayName()
        );
    }

    public PrivateGetUserResponse toPrivateGetResponse(UserEntity entity){
        return new PrivateGetUserResponse(
                entity.getId(),
                entity.getName(),
                entity.getUsername(),
                entity.getDisplayName(),
                entity.getEmail(),
                entity.isVerified()
        );
    }
}