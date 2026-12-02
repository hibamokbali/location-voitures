package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Admin;
import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Utilisateur;
import com.location.locationvoiture.repositories.ClientRepo;
import com.location.locationvoiture.repositories.UtilisateurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService implements IUtilisateurservice {
    @Autowired
    private UtilisateurRepo utilisateurRepo;
    @Autowired
    private ClientRepo clientRepo;
   //
   public Client inscrire(Client c) {
       if (utilisateurRepo.findByEmail(c.getEmail()) != null) {
           return null;
       }
       return clientRepo.save(c);
   }
    public Utilisateur login(String email, String motDepasse) {
        Utilisateur u = utilisateurRepo.findByEmailAndMotDepasse(email, motDepasse);
        if (u != null && !u.isActif()) {
            return null;
        }
        return u;
    }
//
    @Override
    public Client updateClient(Client client, int id) {
        Client c=clientRepo.findById(id).get();
        c.setNom(client.getNom());
        c.setPrenom(client.getPrenom());
        c.setTelephone(client.getTelephone());
        c.setEmail(client.getEmail());
        c.setMotDepasse(client.getMotDepasse());
        return clientRepo.save(c);
    }

    public Client getById(int id) {
        return clientRepo.findById(id).get();
    }

    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }

    public void deleteClient(int id) {
        clientRepo.deleteById(id);

    }
    public Client activerDesactiver(int id) {
        Client c=clientRepo.findById(id).get();
        c.setActif(!c.isActif());
        return clientRepo.save(c);
    }

}
