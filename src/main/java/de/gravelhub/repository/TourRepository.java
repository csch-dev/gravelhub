package de.gravelhub.repository;

import de.gravelhub.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository
    extends JpaRepository<Tour, Long> {
}