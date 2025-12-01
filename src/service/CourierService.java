package service;

import Models.Courier;

import java.util.List;

public interface CourierService {
    String addCourier(Courier courier);

    Courier getAvailableCourier(boolean isTrue);

    List<Courier> getAvailableCouriers();

    List<Courier> getAllCouriers();

    List<Courier> getCourierByRating(double minRating);

    String updateCourierStatus(Long id, boolean isAvailable);

    boolean setCourierRating(Long id, double newRating);
}