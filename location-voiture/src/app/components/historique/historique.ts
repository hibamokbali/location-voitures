import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Reservation } from '../../interfaces/reservation';
import { ReservationService } from '../../services/reservationService';

@Component({
  selector: 'app-historique',
  imports: [RouterLink,FormsModule],
  templateUrl: './historique.html',
  styleUrl: './historique.css',
})
export class Historique implements OnInit {

  reservations: Reservation[] = [];
  user: any = JSON.parse(localStorage.getItem('user') || '{}');

  readonly router: Router = inject(Router);
  readonly reservationService: ReservationService = inject(ReservationService);

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations() {
    this.reservationService.getByClient(this.user.code).subscribe(
      (data) => this.reservations = data);
  }

  annuler(id: number) {
    this.reservationService.annuler(id, this.user.code).subscribe(
      () => this.loadReservations());
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }

}
