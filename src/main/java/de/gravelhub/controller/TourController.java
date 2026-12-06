package de.gravelhub.controller;

import java.util.List;
import de.gravelhub.entity.Tour;
import de.gravelhub.service.TourService;
import de.gravelhub.dto.TourCreateRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
import de.gravelhub.dto.TrackPointDto;

@RestController
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }
    
    @GetMapping("/api/tours")
    public List<Tour> getTours() {
        return tourService.getTours();
    }

    @GetMapping("/api/tours/filter")
    public List<Tour> getToursByMinDistance(@RequestParam("minDistance") Double minDistance) {
          if (minDistance == null || !Double.isFinite(minDistance) || minDistance < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid minimum distance"
            );
        }   
        return tourService.getToursByMinDistance(minDistance);
    }

    @GetMapping("/api/tours/{id}")
    public Tour getTourById(@PathVariable("id") Long id) {
        return tourService.getTourById(id);
    }

    @PostMapping("/api/tours")
    @ResponseStatus(HttpStatus.CREATED)
    public Tour createTour(@Valid @RequestBody TourCreateRequest request) {
            return tourService.createTour(request);
    }

    @PutMapping("/api/tours/{id}")
    public Tour updateTour(@Valid@PathVariable("id") Long id, @RequestBody TourCreateRequest request) {
        return tourService.updateTour(id, request);
    }

    @DeleteMapping("/api/tours/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTour(@PathVariable("id") Long id) {
        tourService.deleteTour(id);
    }

    @GetMapping("/api/tours/{id}/track")
    public List<TrackPointDto> getTrackPoints(@PathVariable("id") Long id) {
        return tourService.getTrackPoints(id);
    }
}