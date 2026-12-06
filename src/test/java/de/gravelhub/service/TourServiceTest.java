package de.gravelhub.service;

import static org.mockito.Mockito.mock;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import de.gravelhub.entity.Tour;
import de.gravelhub.repository.TourRepository;
import de.gravelhub.repository.TrackPointRepository;

public class TourServiceTest {

    @Test 
    void testGetTours() {
        // Arrange
        TourRepository repository = Mockito.mock(TourRepository.class);
        TrackPointRepository trackPointRepository = Mockito.mock(TrackPointRepository.class);   

        TourService service = new TourService(repository, trackPointRepository);

        Mockito.when(repository.findAll()).thenReturn(List.of(
            new Tour("Tour 1", "Description 1", 10.0, 100, 60),
            new Tour("Tour 2", "Description 2", 20.0, 200, 120)
        ));
        // Act
        List<Tour> tours = service.getTours();
        // Assert
        Assertions.assertNotNull(tours);
        Assertions.assertEquals(2, tours.size());
        Mockito.verify(repository, Mockito.times(1)).findAll();
        Mockito.verifyNoInteractions(trackPointRepository);
    }
}
