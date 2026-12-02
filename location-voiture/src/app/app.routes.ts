import { Routes } from '@angular/router';
import { Login } from './components/login/login';
import { Register } from './components/register/register';
import { authGuard } from './guards/auth-guard';
import { Parc } from './components/parc/parc';

import { Historique } from './components/historique/historique';
import { Profil } from './components/profil/profil';
import { adminGuard } from './guards/admin-guard';

import { Cars } from './components/cars/cars';
import { Reservations } from './components/reservations/reservations';
import { Clients } from './components/clients/clients';
import { Dashboard } from './components/dashboard/dashboard';
import { Reservation } from './components/reservation/reservation';
import { Accueil } from './components/accueil/accueil';

export const routes: Routes = [
  { path: '', redirectTo: '/accueil', pathMatch: 'full' }, 
  { path: 'accueil', component: Accueil },
  { path: 'login', component: Login },
  { path: 'register', component: Register },
  { path: 'parc', component: Parc, canActivate: [authGuard] },
  { path: 'reservation/:id', component: Reservation, canActivate: [authGuard] },
  { path: 'historique', component: Historique, canActivate: [authGuard] },
  { path: 'profil', component: Profil, canActivate: [authGuard] },
  { path: 'dashboard', component: Dashboard, canActivate: [adminGuard] },
  { path: 'cars', component: Cars, canActivate: [adminGuard] },
  { path: 'reservations', component: Reservations, canActivate: [adminGuard] },
  { path: 'clients', component: Clients, canActivate: [adminGuard] },
  ];
