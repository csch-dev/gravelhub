package de.gravelhub.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "track_points")
public class TrackPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tour_id", nullable = false)
    private Tour tour;

    private double latitude;
    private double longitude;
    private Double elevation;

    private Instant recordedAt;

    private int pointOrder;

    protected TrackPoint() {
    }

    public TrackPoint(
        Tour tour,
        double latitude,
        double longitude,
        Double elevation,
        Instant recordedAt,
        int pointOrder
    ) {
        this.tour = tour;
        this.latitude = latitude;
        this.longitude = longitude;
        this.elevation = elevation;
        this.recordedAt = recordedAt;
        this.pointOrder = pointOrder;
    }

    public Long getId() {
        return id;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public Double getElevation() {
        return elevation;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }

    public int getPointOrder() {
        return pointOrder;
    }
}
