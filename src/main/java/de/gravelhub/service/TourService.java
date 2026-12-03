package de.gravelhub.service;

import java.util.List;
import de.gravelhub.entity.Tour;
import de.gravelhub.repository.TourRepository;
import de.gravelhub.dto.TourCreateRequest;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import jakarta.transaction.Transactional;

@Service
public class TourService {

    private final TourRepository tourRepository;

    public TourService(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    public List<Tour> getTours() {
        return tourRepository.findAll();
    }
  
    public Tour getTourById(Long id) {
        return tourRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Tour not found"
            ));
    }

    public Tour createTour(TourCreateRequest request) {

        Tour tour = new Tour(
            request.name(),
            request.description(),
            request.distance(),
            request.elevationGain(),
            request.duration()
        );

        return  tourRepository.save(tour);
    }

    @Transactional
    public Tour updateTour(Long id, TourCreateRequest request) {
        
        Tour tour = getTourById(id);

        tour.setName(request.name());
        tour.setDescription(request.description());
        tour.setDistance(request.distance());
        tour.setElevationGain(request.elevationGain());
        tour.setDuration(request.duration());

        return tourRepository.save(tour);
    }

    @Transactional
    public void deleteTour(Long id) {
        Tour tour = getTourById(id);
        tourRepository.delete(tour);
    }
}