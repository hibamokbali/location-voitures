package com.location.locationvoiture.repositories;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Reservation;
import com.location.locationvoiture.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepo extends JpaRepository<Reservation,Long> {
    List<Reservation> findByClient(Client client);
    List<Reservation> findByStatut(String statut);
    List<Reservation> findByDateCreation(LocalDate dateCreation);
    //donne la liste des reservation dune voiture donne dans une periode donee
    @Query("select r from Reservation r where r.car = ?1 and r.statut != 'annulee' and r.dateDebut < ?3 and r.dateFin > ?2")
    List<Reservation>findReservationByCarAndPeriode(Car car,LocalDate dateDebut,LocalDate dateFin);
    @Query("select sum(r.montantTotal) from Reservation r where r.statut = 'terminee'")
    double getChiffreAffairesTotal();
}
