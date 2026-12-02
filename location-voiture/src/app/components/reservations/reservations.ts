import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { Reservation } from '../../interfaces/reservation';
import { ReservationService } from '../../services/reservationService';


@Component({
  selector: 'app-reservations',
  imports: [RouterLink,FormsModule],
  templateUrl: './reservations.html',
  styleUrl: './reservations.css',
})
export class Reservations implements OnInit {

  reservations: Reservation[] = [];

  readonly router: Router = inject(Router);
  readonly reservationService: ReservationService = inject(ReservationService);

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations() {
    this.reservationService.getAll().subscribe(
      (data) => this.reservations = data);
  }

  changerStatut(id: number, statut: string) {
    this.reservationService.changerStatut(id, statut).subscribe(
      () => this.loadReservations());
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
