package de.gravelhub.service;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import de.gravelhub.dto.TrackPointDto;

public class TourStatisticsServiceTest {
    
    @Test 
    void testCalculateStatistics() {
        // Arrange
        TourStatisticsService service = new TourStatisticsService();
        List<TrackPointDto> points = List.of(
            new TrackPointDto(0.0, 0.0, 0.0, null),
            new TrackPointDto(0.1, 0.1, 10.0, null),
            new TrackPointDto(0.2, 0.2, 5.0, null)
        );
        // Act
        var statistics = service.calculateStatistics(points);
        // Assert
        Assertions.assertEquals(10, statistics.elevationGain(), 0.001);
        Assertions.assertEquals(5.0, statistics.elevationLoss(), 0.001);
    }
}
