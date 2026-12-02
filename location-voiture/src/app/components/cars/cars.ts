import { Component, inject, OnInit } from '@angular/core';
import { Car } from '../../interfaces/car';
import { Router, RouterLink } from '@angular/router';
import { carService } from '../../services/carService';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-cars',
  imports: [RouterLink,FormsModule],
  templateUrl: './cars.html',
  styleUrl: './cars.css',
})
export class Cars implements OnInit {

  cars: Car[] = [];
  carForm: any = {};
  carSelected: Car | null = null;
  showForm: boolean = false;
  isEdit: boolean = false;
  marque: string = '';
  couleur: string = '';
  readonly router: Router = inject(Router);
  readonly carService: carService = inject(carService);

  ngOnInit(): void {
    this.loadCars();
  }

  loadCars() {
    this.carService.getAll().subscribe(
      (data) => this.cars = data);
  }

  filtrer() {
    const m = this.marque || '';
    const c = this.couleur || '';
    if (!m && !c) {
      this.loadCars();
      return;
    }
    this.carService.filtrer(m, c).subscribe(
      (data) => this.cars = data);
  }

  reset() {
    this.marque = '';
    this.couleur = '';
    this.loadCars();
  }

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
        () => {
          this.loadCars();
          this.showForm = false;
        });
    } else {
      this.carService.add(this.carForm).subscribe(
        () => {
          this.loadCars();
          this.showForm = false;
        });
    }
  }

  delete(id: number) {
    this.carService.delete(id).subscribe(
      () => this.loadCars());
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
