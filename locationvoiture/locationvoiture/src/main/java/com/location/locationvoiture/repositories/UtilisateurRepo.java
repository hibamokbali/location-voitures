package com.location.locationvoiture.repositories;

import com.location.locationvoiture.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UtilisateurRepo extends JpaRepository<Utilisateur,Integer> {
    Utilisateur findByEmail(String email);
    Utilisateur findByEmailAndMotDepasse(String email, String motDepasse);

}
