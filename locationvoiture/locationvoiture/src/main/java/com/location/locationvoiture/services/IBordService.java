package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Reservation;

import java.time.LocalDate;
import java.util.List;
public interface IBordService {
    public List<Car> getVoituresDisponibles();
    public List<Car> getVoituresLoues();
    public List<Reservation> getReservationsDuJour();
    public double getChiffreAffairesTotal();
    public List<Car> getTop3Cars();


}
