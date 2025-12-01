package service.serviceImpl;

import DataBaza.DataBaza;
import Enums.DeliveryStatus;
import Models.Delivery;
import service.DeliveryService;

import java.util.ArrayList;
import java.util.List;

public class DeliveryServiceImpl implements DeliveryService {
    @Override
    public String addDelivery(Delivery delivery) {
        DataBaza.deliveries.add(delivery);
        return "";
    }

    @Override
    public String deleteDelivery(Long id) {
        boolean delete = DataBaza.deliveries.removeIf(delivery -> delivery.getId() == id);
        if(delete){
            System.out.println("Доставка удалена!");
        }else {
            System.out.println("Доставка с таким именем не найдено!");
        }
        return "";
    }

    @Override
    public List<Delivery> getDeliveriesByStatus(DeliveryStatus status) {
             List<Delivery> result = new ArrayList<>();

             for(Delivery d : DataBaza.deliveries){
                 if(d.getDeliveryStatus() == status){
                     result.add(d);
                 }
             }
        return result;
    }

    @Override
    public Delivery getDeliveryByCourier(Long courierId) {
        for(Delivery d : DataBaza.deliveries){
            if(d.getCourier().equals(courierId)){
                return d;
            }
        }
        return null;
    }

    @Override
    public String upDateDeliveryStatus(Long deliveryId, DeliveryStatus newStatus) {
        for(Delivery d : DataBaza.deliveries){
            if(d.getId() == deliveryId){
                d.setDeliveryStatus(newStatus);
                return "Статус доставки обнавлён!";
            }
        }
        return "Достака с таким id не найдено!";
    }
}
