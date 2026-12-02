import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Client } from '../interfaces/client';
import { Observable } from 'rxjs';
import { Utilisateur } from '../interfaces/utilisateur';
let URL = 'http://localhost:8081/utilisateurs';
@Injectable({
  providedIn: 'root',
})
export class UtilisateurService {
 

  private readonly http: HttpClient = inject(HttpClient);

  inscrire(client: Client): Observable<Client> {
    return this.http.post<Client>(URL + '/inscrire', client);
  }

  login(email: string, motDepasse: string): Observable<Utilisateur> {
    return this.http.post<Utilisateur>(
      URL + '/login?email=' + email + '&motDepasse=' + motDepasse, {});
  }

  updateClient(client: Client, id: number): Observable<Client> {
    return this.http.put<Client>(URL + '/' + id, client);
  }

  getById(id: number): Observable<Client> {
    return this.http.get<Client>(URL + '/' + id);
  }

  getAllClients(): Observable<Client[]> {
    return this.http.get<Client[]>(URL);
  }

  deleteClient(id: number): Observable<void> {
    return this.http.delete<void>(URL + '/' + id);
  }

  activerDesactiver(id: number): Observable<Client> {
    return this.http.put<Client>(URL + '/activerDesactiver/' + id, {});
  }
  
}
