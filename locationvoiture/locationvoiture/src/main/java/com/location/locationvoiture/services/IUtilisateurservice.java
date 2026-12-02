package com.location.locationvoiture.services;

import com.location.locationvoiture.entities.Admin;
import com.location.locationvoiture.entities.Client;
import com.location.locationvoiture.entities.Utilisateur;

import java.util.List;

public interface IUtilisateurservice {
    public Client inscrire(Client c);
    public Utilisateur login(String email,String motDepasse);
    public Client updateClient(Client client,int id);
    public Client getById(int id);
    public List<Client>getAllClients();
    public void deleteClient(int id);
    public Client activerDesactiver(int id);


}





