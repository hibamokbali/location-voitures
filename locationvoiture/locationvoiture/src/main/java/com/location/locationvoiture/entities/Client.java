package com.location.locationvoiture.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("client")
public class Client extends Utilisateur {
    private LocalDate dateInscreption;
    @OneToMany(mappedBy = "client")
    @JsonIgnore
   private List<Reservation> reservations=new ArrayList<>();

    public Client(String nom, String prenom, String email, String motDepasse, String telephone) {
        super(nom, prenom, email, motDepasse, telephone);
        this.dateInscreption = LocalDate.now();

    }

    public Client() {

    }

    public LocalDate getDateInscreption() {
        return dateInscreption;
    }

    public void setDateInscreption(LocalDate dateInscreption) {
        this.dateInscreption = dateInscreption;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    @Override
    public String toString() {
        return "Client{" + super.toString()+"}";
    }
}
