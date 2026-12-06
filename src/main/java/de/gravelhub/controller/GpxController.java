package de.gravelhub.controller;

import java.util.Map;
import java.util.List;
import de.gravelhub.dto.TrackPointDto;
import de.gravelhub.service.GpxService;
import de.gravelhub.service.TourStatisticsService;
import de.gravelhub.dto.TourStatisticsDto;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import de.gravelhub.entity.Tour;
import de.gravelhub.service.GpxImportService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class GpxController {

    private final GpxService gpxService;
    private final TourStatisticsService statisticsService;
    private final GpxImportService gpxImportService;

    public GpxController(GpxService gpxService, TourStatisticsService statisticsService, GpxImportService gpxImportService) {
        this.gpxService = gpxService;
        this.statisticsService = statisticsService;
        this.gpxImportService = gpxImportService;
    }

    @PostMapping(
        value = "/api/gpx/import",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<String, Object> importGpx(
        @RequestParam("file") MultipartFile file
    ) {
        List<TrackPointDto> points =
            gpxService.parseGpx(file);

        TourStatisticsDto statistics =
            statisticsService.calculateStatistics(points);

        return Map.of(
            "filename", String.valueOf(file.getOriginalFilename()),
            "pointCount", points.size(),
            "statistics", statistics,
            "points", points
        );
    }

    @PostMapping(
        value = "/api/gpx/save",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public Tour saveGpx(
        @RequestParam("name") String name,
        @RequestParam("file") MultipartFile file
    ) {
            if (name.isBlank() || name.length() > 255) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid tour name"
            );
        }

        return gpxImportService.importTour(name, file);
    }
}