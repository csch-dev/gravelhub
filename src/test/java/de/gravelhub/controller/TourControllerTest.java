package de.gravelhub.controller;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import de.gravelhub.entity.Tour;
import de.gravelhub.service.TourService;

public class TourControllerTest {
    
    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -50.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY })
    @NullSource
    void shouldRejectNegativeMinDistance(Double minDistance) {
        // Arrange
        TourService service = Mockito.mock(TourService.class);
        TourController controller = new TourController(service);
        // Act
        // Assert
        ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class, () -> {      
            controller.getToursByMinDistance(minDistance);
        });
        Assertions.assertEquals("400 BAD_REQUEST \"Invalid minimum distance\"", exception.getMessage());
        Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        Mockito.verifyNoInteractions(service);
    }   

    @Test
    void shouldReturnToursByMinDistance() {
        // Arrange
        TourService service = Mockito.mock(TourService.class);
        TourController controller = new TourController(service);
        Mockito.when(service.getToursByMinDistance(50.0)).thenReturn(List.of(
            new Tour("Tour 1", "Description 1", 100.0, 100, 60),
            new Tour("Tour 2", "Description 2", 150.0, 200, 80)
        )); 
        // Act
        List<Tour> tours = controller.getToursByMinDistance(50.0);

        // Assert
        Assertions.assertNotNull(tours);
        Assertions.assertEquals(2, tours.size());
        Mockito.verify(service, Mockito.times(1)).getToursByMinDistance(50.0);
        Mockito.verifyNoMoreInteractions(service);
    }
}
