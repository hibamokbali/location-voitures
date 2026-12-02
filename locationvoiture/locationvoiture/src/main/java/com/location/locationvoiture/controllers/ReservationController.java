package com.location.locationvoiture.controllers;

import com.location.locationvoiture.entities.Reservation;
import com.location.locationvoiture.services.IReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController {
    @Autowired
    private IReservationService iReservationService;

    // client réserver
    @PostMapping
    public Reservation add(@RequestParam("clientId") int clientId, @RequestParam("carId") long carId, @RequestParam("dateDebut") String dateDebut, @RequestParam("dateFin") String dateFin) {
        return iReservationService.add(clientId, carId, LocalDate.parse(dateDebut),LocalDate.parse(dateFin));
    }
    // client annuler réservation
    @PutMapping("/annuler/{id}")
    public Reservation annuler(@PathVariable("id") long id,@RequestParam("clientId") int clientId) {
        return iReservationService.annuler(id, clientId);
    }
    // admin changer statut
    @PutMapping("/statut/{id}")
    public Reservation changerStatut(@PathVariable("id") long id,@RequestParam("statut") String statut) {
        return iReservationService.changerStatut(id, statut);
    }

    // toutes les réservations
    @GetMapping
    public List<Reservation> getAll() {
        return iReservationService.getAll();
    }

    // réservations par client
    @GetMapping("/client/{clientId}")
    public List<Reservation> getByClient(@PathVariable("clientId") int clientId) {
        return iReservationService.getByClient(clientId);
    }
}
