package com.location.locationvoiture.controllers;

import com.location.locationvoiture.entities.Car;
import com.location.locationvoiture.services.ICarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
@CrossOrigin(origins = "http://localhost:4200")
public class CarController {
    @Autowired
    private ICarService iCarService;
    // consulter toutes les voitures
    @GetMapping
    public List<Car> getAll() {
        return iCarService.getAll();
    }

    // voir détails voiture
    @GetMapping("/{id}")
    public Car getById(@PathVariable("id") long id) {
        return iCarService.getById(id);
    }

    // filtrer par statut
    @GetMapping("/statut")
    public List<Car> getByStatut(@RequestParam("statut") String statut) {
        return iCarService.getByStatut(statut);
    }

    // filtrer par marque et couleur
    @GetMapping("/filtrer")
    public List<Car> getByMarqueAndCouleur(@RequestParam(value = "marque", defaultValue = "") String marque,@RequestParam(value = "couleur", defaultValue = "") String couleur) {
        return iCarService.getByMarqueAndCouleur(marque, couleur);
    }

    // ajouter voiture
    @PostMapping
    public Car add(@RequestBody Car car) {
        return iCarService.add(car);
    }

    // modifier voiture
    @PutMapping("/{id}")
    public Car update(@RequestBody Car car,
                      @PathVariable("id") long id) {
        return iCarService.update(car, id);
    }

    // supprimer voiture
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") long id) {
        iCarService.delete(id);
    }

    // top 3 voitures louées
    @GetMapping("/top3")
    public List<Car> getTop3() {
        return iCarService.getTop3CarsLouees();
    }
}
