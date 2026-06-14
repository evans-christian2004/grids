package com.grids.user.dto;

import java.time.Instant;
import java.util.UUID;

public record CreateUserResponse(
        UUID id,
        String name,
        String email,
        String username,
        String displayName,
        Instant CreatedAt
) {}
