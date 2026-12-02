package com.location.locationvoiture.repositories;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CarRepo extends JpaRepository<Car,Long> {
    List<Car> findByStatut(String statut);
    List<Car> findByCouleur(String couleur);
    List<Car> findByMarque(String marque);
    @Query("select c from Car c where " + "(:marque = '' or lower(c.marque) = lower(:marque)) and " + "(:couleur = '' or lower(c.couleur) = lower(:couleur)) and " + "c.statut = 'disponible'")
    List<Car> findByMarqueAndCouleur (@Param("marque") String marque,@Param("couleur") String couleur);
    @Query("select r.car from Reservation r group by r.car  order by count(r)desc limit 3")
    List<Car>findTop3CaresLouees();

}
