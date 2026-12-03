package de.gravelhub.dto;

import jakarta.validation.constraints.*;

public record TourCreateRequest(

    @NotBlank
    @Size(max = 255)
    String name,

    @Size(max = 2000)
    String description,

    @Positive
    double distance,

    @PositiveOrZero
    int elevationGain,

    @Positive
    int duration

) {}