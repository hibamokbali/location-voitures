package com.location.locationvoiture.controllers;

import com.location.locationvoiture.entities.Admin;
import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Utilisateur;
import com.location.locationvoiture.services.IUtilisateurservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/utilisateurs")
@CrossOrigin(origins = "http://localhost:4200")
public class UtilisateurController {
    @Autowired
    private IUtilisateurservice iUtilisateurservice;
    // inscription client
    @PostMapping("/inscrire")
    public Client inscrire(@RequestBody Client client) {
        return iUtilisateurservice.inscrire(client);
    }

    // login client + admin
    @PostMapping("/login")
    public Utilisateur login(@RequestParam("email") String email,
                             @RequestParam("motDepasse") String motDepasse) {
        return iUtilisateurservice.login(email, motDepasse);
    }

    // consulter tous les clients
    @GetMapping
    public List<Client> getAllClients() {
        return iUtilisateurservice.getAllClients();
    }

    // get client by id
    @GetMapping("/{id}")
    public Client getById(@PathVariable("id") int code) {
        return iUtilisateurservice.getById(code);
    }

    // modifier profil client
    @PutMapping("/{id}")
    public Client updateClient(@RequestBody Client client,
                               @PathVariable("id") int code) {
        return iUtilisateurservice.updateClient(client, code);
    }

    // supprimer client
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable("id") int code) {
        iUtilisateurservice.deleteClient(code);
    }

    // activer/désactiver compte
    @PutMapping("/activerDesactiver/{id}")
    public Client activerDesactiver(@PathVariable("id") int code) {
        return iUtilisateurservice.activerDesactiver(code);
    }


}
