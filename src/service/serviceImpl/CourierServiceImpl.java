package service.serviceImpl;

import DataBaza.DataBaza;
import Models.Courier;
import service.CourierService;

import java.util.ArrayList;
import java.util.List;

public class CourierServiceImpl implements CourierService {
    @Override
    public String addCourier(Courier courier) {
        DataBaza.couriers.add(courier);
        return "Курьер добавлен!";
    }

    @Override
    public Courier getAvailableCourier(boolean isTrue) {
        for (Courier c : DataBaza.couriers){
            if(c.isAvailable() == isTrue){
                return c;
            }
        }
        return null;
    }

    @Override
    public List<Courier> getAvailableCouriers() {
        List<Courier> result = new ArrayList<>();

        for(Courier c : DataBaza.couriers){
            if(c.isAvailable()){
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public List<Courier> getAllCouriers() {
        return DataBaza.couriers;
    }

    @Override
    public List<Courier> getCourierByRating(double minRating) {
        List<Courier> result = new ArrayList<>();

        for(Courier c : DataBaza.couriers){
            if(c.getRating() > minRating){
                result.add(c);
            }
        }
        return result;
    }

    @Override
    public String updateCourierStatus(Long id, boolean isAvailable) {
        for(Courier c : DataBaza.couriers){
            if(c.getId().equals(id)){
                c.setAvailable(isAvailable);
                return "Статус курьера обнавлён!";
            }
        }
        return "Курьер с таким id не найден!";
    }

    @Override
    public boolean setCourierRating(Long id, double newRating) {
        for(Courier c : DataBaza.couriers){
            if (c.getId().equals(id)) {
                c.setRating((int) newRating);
                return false;
            }
        }
        System.out.println("Курьер с таким id не найден!");
        return false;
    }
    }

