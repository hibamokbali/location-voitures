package com.location.locationvoiture.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("admin")
public class Admin extends Utilisateur {
    public Admin() {
    }
    public Admin(String nom, String prenom, String email, String motDepasse, String telephone) {
        super(nom, prenom, email, motDepasse, telephone);
    }
    @Override
    public String toString() {
        return "Admin{"+super.toString()+"}";
    }
}
