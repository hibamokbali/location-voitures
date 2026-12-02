import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { carService } from '../../services/carService';
import { ReservationService } from '../../services/reservationService';
import { Car } from '../../interfaces/car';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-reservation',
  imports: [RouterLink,FormsModule,CommonModule],
  templateUrl: './reservation.html',
  styleUrl: './reservation.css',
})
export class Reservation implements OnInit {

  car: Car | null = null;
  dateDebut: string = '';
  dateFin: string = '';
  succes: boolean = false;
  erreur: string = '';
  user: any = JSON.parse(localStorage.getItem('user') || '{}');

  readonly route: ActivatedRoute = inject(ActivatedRoute);
  readonly router: Router = inject(Router);
  readonly carService: carService = inject(carService);
  readonly reservationService: ReservationService = inject(ReservationService);

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.carService.getById(Number(id)).subscribe(
        (data) => this.car = data);
    }
  }

  reserver() {
    // RG03 - vérifier dates
    if (!this.dateDebut || !this.dateFin) {
      this.erreur = 'Veuillez remplir les dates !';
      return;
    }

    const debut = new Date(this.dateDebut);
    const fin = new Date(this.dateFin);
    const aujourdhui = new Date();
    aujourdhui.setHours(0, 0, 0, 0);

    // date début < aujourd'hui
    if (debut < aujourdhui) {
      this.erreur = 'La date de début ne peut pas être dans le passé !';
      return;
    }

    // date début < date fin
    if (debut >= fin) {
      this.erreur = 'La date de fin doit être après la date de début !';
      return;
    }

    this.reservationService.add(
      this.user.code,
      this.car!.id,
      this.dateDebut,
      this.dateFin
    ).subscribe((data: any) => {
      if (data) {
        this.succes = true;
        setTimeout(() => this.router.navigate(['/historique']), 2000);
      } else {
        this.erreur = 'Véhicule déjà réservé sur cette période !';
      }
    });
  }

  logout() {
    localStorage.removeItem('user');
  }
}
