import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Reservation } from '../interfaces/reservation';
let URL = 'http://localhost:8081/reservations';
@Injectable({
  providedIn: 'root',
})
export class ReservationService {
  private readonly http: HttpClient = inject(HttpClient);

  add(clientId: number, carId: number,
      dateDebut: string, dateFin: string): Observable<Reservation> {
    return this.http.post<Reservation>(
      URL + '?clientId=' + clientId + '&carId=' + carId +
      '&dateDebut=' + dateDebut + '&dateFin=' + dateFin, {});
  }

  annuler(id: number, clientId: number): Observable<Reservation> {
    return this.http.put<Reservation>(
      URL + '/annuler/' + id + '?clientId=' + clientId, {});
  }

  changerStatut(id: number, statut: string): Observable<Reservation> {
    return this.http.put<Reservation>(
      URL + '/statut/' + id + '?statut=' + statut, {});
  }

  getAll(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(URL);
  }

  getByClient(clientId: number): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(URL + '/client/' + clientId);
  }
  
}
