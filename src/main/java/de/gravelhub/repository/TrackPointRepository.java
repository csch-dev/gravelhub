package de.gravelhub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import de.gravelhub.entity.TrackPoint;

public interface TrackPointRepository extends JpaRepository<TrackPoint, Long> {
    List<TrackPoint> findByTour_IdOrderByPointOrderAsc(Long tourId);
}