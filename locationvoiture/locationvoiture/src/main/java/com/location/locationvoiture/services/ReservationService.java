package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Reservation;
import com.location.locationvoiture.repositories.CarRepo;
import com.location.locationvoiture.repositories.ClientRepo;
import com.location.locationvoiture.repositories.ReservationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class ReservationService implements IReservationService{
    @Autowired
    private ReservationRepo reservationRepo;
    @Autowired
    private CarRepo carRepo;

    @Autowired
    private ClientRepo clientRepo;
    //regle3 :reserver
    public Reservation add(int clientId, long carId, LocalDate dateDebut, LocalDate dateFin) {
        Client client = clientRepo.findById(clientId).get();
        Car car = carRepo.findById(carId).get();
        if (dateDebut.isBefore(dateFin) && reservationRepo.findReservationByCarAndPeriode(car, dateDebut, dateFin).isEmpty()){
        return reservationRepo.save(new Reservation(dateDebut, dateFin, client, car));}
        return null;
    }
//regle 4:annuler
    public Reservation annuler(long id, int clientId) {
        Reservation r = reservationRepo.findById(id).get();
        r.setStatut("annulee");
        r.getCar().setStatut("disponible");
        carRepo.save(r.getCar());
        return reservationRepo.save(r);
    }
//regle4:changer statut
    public Reservation changerStatut(long id, String statut) {
        Reservation r = reservationRepo.findById(id).get();
        r.setStatut(statut);
        if (statut.equals("confirmee"))
            r.getCar().setStatut("indisponible");
        if (statut.equals("terminee") || statut.equals("annulee"))
            r.getCar().setStatut("disponible");
        carRepo.save(r.getCar());
        return reservationRepo.save(r);
    }

    public List<Reservation> getAll() {
        return reservationRepo.findAll();
    }

    public List<Reservation> getByClient(int clientId) {
        Client client = clientRepo.findById(clientId).get();
        return reservationRepo.findByClient(client);
    }
}
