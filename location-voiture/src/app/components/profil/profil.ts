import { CommonModule } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { UtilisateurService } from '../../services/utilisateurService';

@Component({
  selector: 'app-profil',
  imports: [RouterLink,FormsModule,CommonModule],
  templateUrl: './profil.html',
  styleUrl: './profil.css',
})
export class Profil implements OnInit {

  client: any = {};
  succes: boolean = false;
  user: any = JSON.parse(localStorage.getItem('user') || '{}');

  readonly router: Router = inject(Router);
  readonly utilisateurService: UtilisateurService = inject(UtilisateurService);

  ngOnInit(): void {
    this.utilisateurService.getById(this.user.code).subscribe(
      (data) => this.client = data);
  }

  update() {
    this.utilisateurService.updateClient(this.client, this.user.code).subscribe(
      (data) => {
        this.succes = true;
        setTimeout(() => this.succes = false, 3000);
      });
  }

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
