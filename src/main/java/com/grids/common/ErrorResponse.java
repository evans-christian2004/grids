package com.grids.common;

import java.time.LocalDateTime;

public record ErrorResponse (
    LocalDateTime timestamp,
    String message,
    String details
) {}
