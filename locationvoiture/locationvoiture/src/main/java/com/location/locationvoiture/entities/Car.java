package com.location.locationvoiture.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String marque;
    private String modele;
    private String couleur;
    @Column(length= 400)
    private String descreption;
    private String photo;
    private Double prixJour;
    private String statut;
    @OneToMany(mappedBy = "car")
    @JsonIgnore
    private List<Reservation> reservations=new ArrayList<>();


    public Car() {
    }

    public Car( String marque, String modele, String couleur, String descreption, String photo, Double prixJour) {
        this.marque = marque;
        this.modele = modele;
        this.couleur = couleur;
        this.descreption = descreption;
        this.photo = photo;
        this.prixJour = prixJour;
        this.statut ="disponible" ;
    }
    public Boolean estDisponible() {
        return this.statut.equals("disponible");
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getDescreption() {
        return descreption;
    }

    public void setDescreption(String descreption) {
        this.descreption = descreption;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Double getPrixJour() {
        return prixJour;
    }

    public void setPrixJour(Double prixJour) {
        this.prixJour = prixJour;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", couleur='" + couleur + '\'' +
                ", descreption='" + descreption + '\'' +
                ", photo='" + photo + '\'' +
                ", prixJour=" + prixJour +
                ", statut='" + statut + '\'' +
                '}';
    }
}
