import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Car } from '../interfaces/car';
let URL = 'http://localhost:8081/cars';
@Injectable({
  providedIn: 'root',
})
export class carService {
  private readonly http: HttpClient = inject(HttpClient);

  getAll(): Observable<Car[]> {
    return this.http.get<Car[]>(URL);
  }

  getById(id: number): Observable<Car> {
    return this.http.get<Car>(URL + '/' + id);
  }

  getByStatut(statut: string): Observable<Car[]> {
    return this.http.get<Car[]>(URL + '/statut?statut=' + statut);
  }

  filtrer(marque: string, couleur: string): Observable<Car[]> {
    return this.http.get<Car[]>(
      URL + '/filtrer?marque=' + marque + '&couleur=' + couleur);
  }

  add(car: Car): Observable<Car> {
    return this.http.post<Car>(URL, car);
  }

  update(car: Car, id: number): Observable<Car> {
    return this.http.put<Car>(URL + '/' + id, car);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(URL + '/' + id);
  }

  getTop3(): Observable<Car[]> {
    return this.http.get<Car[]>(URL + '/top3');
  }
  
}
