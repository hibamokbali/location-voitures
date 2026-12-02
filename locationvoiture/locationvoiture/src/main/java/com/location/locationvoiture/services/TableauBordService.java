package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Reservation;
import com.location.locationvoiture.repositories.CarRepo;
import com.location.locationvoiture.repositories.ReservationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class TableauBordService implements IBordService{
    @Autowired
    private CarRepo carRepo;

    @Autowired
    private ReservationRepo reservationRepo;


    public List<Car> getVoituresDisponibles() {
        return carRepo.findByStatut("disponible");
    }

    public List<Car> getVoituresLoues() {
        return carRepo.findByStatut("indisponible");
    }

    public List<Reservation> getReservationsDuJour() {
        return reservationRepo.findByDateCreation(LocalDate.now());
    }

    public double getChiffreAffairesTotal() {
        double total= reservationRepo.getChiffreAffairesTotal();
        if( total>0.0){
            return total;
        }
        return 0.0;
    }

    public List<Car> getTop3Cars() {
        return carRepo.findTop3CaresLouees();
    }

}
