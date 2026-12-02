package com.location.locationvoiture.repositories;

import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepo extends JpaRepository<Client,Integer> {

    //jai garde ce repositorie pour utiliser find all
}

