import { Component, inject, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { UtilisateurService } from '../../services/utilisateurService';

@Component({
  selector: 'app-register',
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register implements OnInit {

  registerForm!: FormGroup;
  erreur: string = '';
  succes: boolean = false;

  readonly fb: FormBuilder = inject(FormBuilder);
  readonly router: Router = inject(Router);
  readonly utilisateurService: UtilisateurService = inject(UtilisateurService);

  ngOnInit(): void {
    this.registerForm = this.fb.nonNullable.group({
      nom: [''],
      prenom: [''],
      email: [''],
      telephone: [''],
      motDepasse: ['']
    });
  }

  onSubmit() {
    const client = this.registerForm.value;
    this.utilisateurService.inscrire(this.registerForm.value).subscribe((data: any) => {
      if (data) {
        this.succes = true;
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      } else {
        this.erreur = 'le mail existe deja  !';
      }
    });
  }
}
