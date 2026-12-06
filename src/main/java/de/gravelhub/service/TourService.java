package de.gravelhub.service;

import java.util.List;
import de.gravelhub.entity.Tour;
import de.gravelhub.repository.TourRepository;
import de.gravelhub.dto.TourCreateRequest;
import de.gravelhub.exception.TourNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import de.gravelhub.repository.TrackPointRepository;
import de.gravelhub.dto.TrackPointDto;

@Service
public class TourService {

    private final TourRepository tourRepository;
    private final TrackPointRepository trackPointRepository;

    public TourService(TourRepository tourRepository, TrackPointRepository trackPointRepository) {
        this.tourRepository = tourRepository;
        this.trackPointRepository = trackPointRepository;
    }

    public List<Tour> getTours() {
        return tourRepository.findAll();
    }

    public List<Tour> getToursByMinDistance(double minDistance) {
        return tourRepository.findByDistanceGreaterThanEqual(minDistance);
    }
  
    public Tour getTourById(Long id) {
        return tourRepository.findById(id)
            .orElseThrow(() -> new TourNotFoundException(id));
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

    @Transactional(readOnly = true)
    public List<TrackPointDto> getTrackPoints(Long tourId) {

        getTourById(tourId);

        return trackPointRepository
            .findByTour_IdOrderByPointOrderAsc(tourId)
            .stream()
            .map(point -> new TrackPointDto(
                point.getLatitude(),
                point.getLongitude(),
                point.getElevation(),
                point.getRecordedAt()
            ))
            .toList();
    }
}