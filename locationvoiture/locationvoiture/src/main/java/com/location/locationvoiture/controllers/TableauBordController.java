package com.location.locationvoiture.controllers;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Reservation;
import com.location.locationvoiture.services.IBordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin
        (origins = "http://localhost:4200")
public class TableauBordController {
    @Autowired
    private IBordService iBordService;

    //    voitures disponibles
    @GetMapping("/disponibles")
    public List<Car> getVoituresDisponibles() {
        return iBordService.getVoituresDisponibles();
    }

    // voitures louées
    @GetMapping("/louees")
    public List<Car> getVoituresLouees() {
        return iBordService.getVoituresLoues();
    }

    // réservations du jour
    @GetMapping("/reservationsDuJour")
    public List<Reservation> getReservationsDuJour() {
        return iBordService.getReservationsDuJour();
    }

    //  chiffre d'affaires total
    @GetMapping("/chiffreAffaires")
    public double getChiffreAffairesTotal() {
        return iBordService.getChiffreAffairesTotal();
    }

    // top 3 voitures
    @GetMapping("/top3")
    public List<Car> getTop3Cars() {
        return iBordService.getTop3Cars();
    }


}
