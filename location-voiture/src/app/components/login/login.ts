import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import {  UtilisateurService } from '../../services/utilisateurService';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule,RouterLink,CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login implements OnInit{
  loginForm!: FormGroup;
  erreur: boolean = false;

  readonly fb: FormBuilder = inject(FormBuilder);
  readonly router: Router = inject(Router);
  readonly utilisateurService: UtilisateurService = inject(UtilisateurService);

  ngOnInit(): void {
    this.loginForm = this.fb.nonNullable.group({
      email: [''],
      motDepasse: ['']
    });
  }

  onSubmit() {
    const email = this.loginForm.get('email')?.value;
    const motDepasse = this.loginForm.get('motDepasse')?.value;

    this.utilisateurService.login(email, motDepasse).subscribe((user: any) => {
      if (user) {
          localStorage.setItem('user', JSON.stringify(user));
          if (user.role === 'admin') {
              this.router.navigate(['/dashboard']);
          } else {
              this.router.navigate(['/parc']);
          }
      } else {
          this.erreur = true; 
      }
  });
  }
  

}
