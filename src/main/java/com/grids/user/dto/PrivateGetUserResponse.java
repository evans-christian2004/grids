package com.grids.user.dto;

import java.util.UUID;

public record PrivateGetUserResponse(
    UUID id,
    String name,
    String username,
    String displayName,
    String email,
    boolean isVerified
){}
