package de.gravelhub.dto;

import jakarta.validation.constraints.*;

public record TourCreateRequest(

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name is too long")
    String name,

    @Size(max = 2000, message = "Description is too long")
    String description,

    @Positive(message = "Distance must be positive")
    double distance,

    @PositiveOrZero(message = "Elevation gain must not be negative")
    int elevationGain,

    @Positive(message = "Duration must be positive")
    int duration
) {}