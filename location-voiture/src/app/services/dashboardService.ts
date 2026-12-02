import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Car } from '../interfaces/car'
import { Reservation } from '../interfaces/reservation';
let URL = 'http://localhost:8081/dashboard';
@Injectable({
  providedIn: 'root',
})
export class DashboardService {
  private readonly http: HttpClient = inject(HttpClient);

  getVoituresDisponibles(): Observable<Car[]> {
    return this.http.get<Car[]>(URL + '/disponibles');
  }

  getVoituresLouees(): Observable<Car[]> {
    return this.http.get<Car[]>(URL + '/louees');
  }

  getReservationsDuJour(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(URL + '/reservationsDuJour');
  }

  getChiffreAffaires(): Observable<number> {
    return this.http.get<number>(URL + '/chiffreAffaires');
  }

  getTop3(): Observable<Car[]> {
    return this.http.get<Car[]>(URL + '/top3');
  }
  
}
