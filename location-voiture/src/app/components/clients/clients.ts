import { Component, inject, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { UtilisateurService } from '../../services/utilisateurService';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-clients',
  imports: [RouterLink,FormsModule,CommonModule],
  templateUrl: './clients.html',
  styleUrl: './clients.css',
})
export class Clients  implements OnInit {

  clients: any[] = [];

  readonly router: Router = inject(Router);
  readonly utilisateurService: UtilisateurService = inject(UtilisateurService);

  ngOnInit(): void {
    this.loadClients();
  }

  loadClients() {
    this.utilisateurService.getAllClients().subscribe(
      (data) => this.clients = data);
  }

  activerDesactiver(id: number) {
    this.utilisateurService.activerDesactiver(id).subscribe(
      () => this.loadClients());
  }

  delete(id: number) {
    this.utilisateurService.deleteClient(id).subscribe(
      () => this.loadClients());
  }
  

  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }

}
