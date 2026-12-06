package de.gravelhub.service;

import java.util.List;
import java.time.Duration;

import de.gravelhub.dto.TrackPointDto;
import de.gravelhub.dto.TourStatisticsDto;

import org.springframework.stereotype.Service;

@Service
public class TourStatisticsService {

    private static final double EARTH_RADIUS_KM = 6371.0;

    private double calculateDistance(TrackPointDto start, TrackPointDto end) {
        double lat1 = Math.toRadians(start.latitude());
        double lat2 = Math.toRadians(end.latitude());

        double deltaLat = lat2 - lat1;

        double deltaLon = Math.toRadians(
            end.longitude() - start.longitude()
        );

        double a =
            Math.pow(Math.sin(deltaLat / 2), 2)
            + Math.cos(lat1)
            * Math.cos(lat2)
            * Math.pow(Math.sin(deltaLon / 2), 2);

        double c = 2 * Math.asin(
            Math.sqrt(Math.min(1.0, a))
        );

        return EARTH_RADIUS_KM * c;
    }

    public TourStatisticsDto calculateStatistics(List<TrackPointDto> points) {
        double distance = 0;
        double elevationGain = 0;
        double elevationLoss = 0;

        for (int i = 1; i < points.size(); i++) {

            TrackPointDto previous = points.get(i - 1);
            TrackPointDto current = points.get(i);

            distance += calculateDistance(
                previous, current
            );

            if (previous.elevation() != null
                    && current.elevation() != null) {

                double difference =
                    current.elevation()
                    - previous.elevation();

                if (difference > 0) {
                    elevationGain += difference;
                } else {
                    elevationLoss += Math.abs(difference);
                }
            }
        }

        Long durationSeconds = null;
        Double averageSpeed = null;

        if (points.size() >= 2) {

            TrackPointDto first = points.getFirst();
            TrackPointDto last = points.getLast();

            if (first.time() != null
                    && last.time() != null) {

                long seconds = Duration.between(
                    first.time(),
                    last.time()
                ).getSeconds();

                if (seconds > 0) {
                    durationSeconds = seconds;

                    averageSpeed =
                        distance / (seconds / 3600.0);
                }
            }
        }

        return new TourStatisticsDto(
            distance,
            elevationGain,
            elevationLoss,
            durationSeconds,
            averageSpeed
        );
    }
}