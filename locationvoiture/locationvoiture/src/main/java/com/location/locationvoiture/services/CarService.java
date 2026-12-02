package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.repositories.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CarService implements ICarService {

    @Autowired
    private CarRepo carRepo;

    public Car add(Car c) {
        return carRepo.save(c);
    }


    public Car update(Car car, long id) {
        Car c = carRepo.findById(id).get();
        c.setMarque(car.getMarque());
        c.setModele(car.getModele());
        c.setCouleur(car.getCouleur());
        c.setDescreption(car.getDescreption());
        c.setPhoto(car.getPhoto());
        c.setPrixJour(car.getPrixJour());
        return carRepo.save(c);
    }

    public void delete(long id) {
        carRepo.deleteById(id);

    }

    public List<Car> getAll() {
        return carRepo.findAll();
    }

    public Car getById(long id) {
        return carRepo.findById(id).get();
    }

    public List<Car> getByStatut(String statut) {
        return carRepo.findByStatut(statut);
    }


    public List<Car> getByMarqueAndCouleur(String marque,String couleur) {
        return carRepo.findByMarqueAndCouleur(marque,couleur);
    }


    public List<Car> getTop3CarsLouees() {
        return carRepo.findTop3CaresLouees();
    }
}
