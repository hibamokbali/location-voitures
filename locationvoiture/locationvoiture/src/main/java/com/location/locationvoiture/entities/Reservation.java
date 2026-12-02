package com.location.locationvoiture.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@SuppressWarnings("ALL")
@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateCreation;
    private String statut;
    private Double montantTotal;
    @ManyToOne
    @JoinColumn(name = "idClient")
    private Client client;
    @ManyToOne
    @JoinColumn(name = "idCar")
    private Car car;
    public Reservation(){

    }

    public int getNbJours() {
        return (int) ChronoUnit.DAYS.between(dateDebut, dateFin);
    }
    public Double calculerMontatnt(){
        if (car!=null && dateDebut!=null&& dateFin!=null)
            return getNbJours()*car.getPrixJour();
        else return 0.0;}

    public Reservation( LocalDate dateDebut, LocalDate dateFin,   Client client, Car car) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.car = car;
        this.dateCreation = LocalDate.now();
        this.statut = "enAttente";
        this.montantTotal = calculerMontatnt();
        this.client = client;

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", dateCreation=" + dateCreation +
                ", statut='" + statut + '\'' +
                ", montantTotal=" + montantTotal +
                ", Codeclient=" + (client != null ? client.getCode() : null) +
                ",  Idcar=" + (car != null ? car.getId() : null) +
                '}';
    }
}



