package de.gravelhub.dto;

import java.time.Instant;

public record TrackPointDto(
    double latitude,
    double longitude,
    Double elevation,
    Instant time
) {}