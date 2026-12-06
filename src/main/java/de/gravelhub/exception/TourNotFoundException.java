package de.gravelhub.exception;

public class TourNotFoundException extends RuntimeException {

    public TourNotFoundException(Long id) {
        super("Tour with ID " + id + " not found");
    }
}