package service;

import Enums.DeliveryStatus;
import Models.Delivery;

import java.util.List;

public interface DeliveryService {
    String addDelivery(Delivery delivery);
    String deleteDelivery(Long id);
    List<Delivery> getDeliveriesByStatus(DeliveryStatus status);
    Delivery getDeliveryByCourier(Long courierId);
    String upDateDeliveryStatus(Long deliveryId, DeliveryStatus newStatus);


}
