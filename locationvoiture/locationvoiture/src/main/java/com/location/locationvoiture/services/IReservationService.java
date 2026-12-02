package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    public Reservation add(int clientId, long carId, LocalDate dateDebut, LocalDate dateFin);
    public Reservation annuler(long id, int clientId);
    public Reservation changerStatut(long id, String statut);
    public List<Reservation> getAll();
    public List<Reservation> getByClient(int clientId);
}
