package com.grids.user.dto;

import java.util.UUID;

public record PublicGetUserResponse(
        UUID id,
        String name,
        String username,
        String displayName
) {}