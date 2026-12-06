package de.gravelhub.dto;

public record TourStatisticsDto(
    double distanceKm,
    double elevationGain,
    double elevationLoss,
    Long durationSeconds,
    Double averageSpeedKmh
) {}
