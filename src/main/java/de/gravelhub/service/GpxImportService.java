package de.gravelhub.service;

import java.util.List;

import de.gravelhub.dto.TrackPointDto;
import de.gravelhub.dto.TourStatisticsDto;
import de.gravelhub.entity.Tour;
import de.gravelhub.entity.TrackPoint;
import de.gravelhub.repository.TourRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GpxImportService {

    private final GpxService gpxService;
    private final TourStatisticsService statisticsService;
    private final TourRepository tourRepository;

    public GpxImportService(GpxService gpxService, TourStatisticsService statisticsService, TourRepository tourRepository) {
        this.gpxService = gpxService;
        this.statisticsService = statisticsService;
        this.tourRepository = tourRepository;
    }

    @Transactional
    public Tour importTour(String name, MultipartFile file) {

        List<TrackPointDto> points = gpxService.parseGpx(file);

        if (points.size() < 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least two GPS points are required");
        }

        for (TrackPointDto point : points) {
            if (!Double.isFinite(point.latitude())
                    || !Double.isFinite(point.longitude())
                    || Math.abs(point.latitude()) > 90
                    || Math.abs(point.longitude()) > 180
                    || (point.elevation() != null
                        && !Double.isFinite(point.elevation()))) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid GPS point");
            }
        }

        TourStatisticsDto statistics =
            statisticsService.calculateStatistics(points);

        Integer durationMinutes =
            statistics.durationSeconds() == null
                ? null
                : Math.toIntExact(Math.round(statistics.durationSeconds() / 60.0));

        Tour tour = new Tour(
            name,
            "Imported from GPX",
            statistics.distanceKm(),
            (int) Math.round(statistics.elevationGain()),
            durationMinutes
        );

        for (int i = 0; i < points.size(); i++) {

            TrackPointDto point = points.get(i);

            TrackPoint trackPoint = new TrackPoint(
                tour,
                point.latitude(),
                point.longitude(),
                point.elevation(),
                point.time(),
                i
            );

            tour.addTrackPoint(trackPoint);
        }

        return tourRepository.save(tour);
    }
}