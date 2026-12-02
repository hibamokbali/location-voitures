import { Component, inject, OnInit } from '@angular/core';
import { Car } from '../../interfaces/car';
import { carService } from '../../services/carService';
import { Router, RouterLink } from '@angular/router';
import { FormsModule, NgModel } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-parc',
  imports: [RouterLink,FormsModule,CommonModule],
  templateUrl: './parc.html',
  styleUrl: './parc.css',
})
export class Parc implements OnInit {
  
readonly router: Router = inject(Router);
cars: Car[] = [];
carSelected: Car | null = null;
carForm: any = {};
showForm: boolean = false;
isEdit: boolean = false;
marque: string = '';
couleur: string = '';
user: any = JSON.parse(localStorage.getItem('user') || '{}');

readonly carService: carService = inject(carService);

ngOnInit(): void {
  this.loadCars();
}

loadCars() {
  // CLIENT → voitures disponibles / ADMIN → toutes les voitures
  if (this.user.role === 'admin') {
    this.carService.getAll().subscribe((data) => this.cars = data);
  } else {
    this.carService.getByStatut('disponible').subscribe((data) => this.cars = data);
  }
}

filtrer() {
  const m = this.marque || '';
  const c = this.couleur || '';
  if (!m && !c) {
    this.loadCars();
    return;
  }
  this.carService.filtrer(m, c).subscribe((data) => this.cars = data);
}

reset() {
  this.marque = '';
  this.couleur = '';
  this.loadCars();
}

voirDetails(car: Car) {
  this.carSelected = car;
}

fermerDetails() {
  this.carSelected = null;
}

// ===== ADMIN =====
openAdd() {
  this.carForm = {};
  this.isEdit = false;
  this.showForm = true;
}

openEdit(car: Car) {
  this.carForm = { ...car };
  this.isEdit = true;
  this.showForm = true;
}

save() {
  if (this.isEdit) {
    this.carService.update(this.carForm, this.carForm.id).subscribe(
      () => { this.loadCars(); this.showForm = false; });
  } else {
    this.carService.add(this.carForm).subscribe(
      () => { this.loadCars(); this.showForm = false; });
  }
}

delete(id: number) {
  this.carService.delete(id).subscribe(() => this.loadCars());
}

onImgError(event: any) {
  event.target.style.display = 'none';
}

logout() {
  localStorage.removeItem('user');
  this.router.navigate(['/login']);
}
}
