package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Car;

import java.util.List;

public interface ICarService {
    public Car add(Car c);
    public Car update(Car car,long id);
    public void delete(long id);
    public  List<Car>getAll();
    public Car getById(long id);
    public  List<Car>getByStatut(String statut);
    public  List<Car>getByMarqueAndCouleur(String marque,String couleur);
    public  List<Car>getTop3CarsLouees();


}
