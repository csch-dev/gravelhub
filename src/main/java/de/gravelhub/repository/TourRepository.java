package de.gravelhub.repository;

import de.gravelhub.entity.Tour;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository extends JpaRepository<Tour, Long> {
    List<Tour> findByDistanceGreaterThanEqual(double minDistance);
}