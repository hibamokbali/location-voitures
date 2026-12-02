import { Component, inject, OnInit } from '@angular/core';
import { Car } from '../../interfaces/car';
import { DashboardService } from '../../services/dashboardService';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Reservation } from '../../interfaces/reservation';

@Component({
  selector: 'app-dashboard',
  imports: [RouterLink,CommonModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {
    
    readonly router: Router = inject(Router);
  voituresDisponibles: Car[] = [];
  voituresLouees: Car[] = [];
  reservationsDuJour: Reservation[] = [];
  chiffreAffaires: number = 0;
  top3Cars: Car[] = [];

  readonly dashboardService: DashboardService = inject(DashboardService);

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard() {
    this.dashboardService.getVoituresDisponibles().subscribe(
      (data) => this.voituresDisponibles = data);

    this.dashboardService.getVoituresLouees().subscribe(
      (data) => this.voituresLouees = data);

    this.dashboardService.getReservationsDuJour().subscribe(
      (data) => this.reservationsDuJour = data);

    this.dashboardService.getChiffreAffaires().subscribe(
      (data) => this.chiffreAffaires = data);

    this.dashboardService.getTop3().subscribe(
      (data) => this.top3Cars = data);
  }
  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
  


}
