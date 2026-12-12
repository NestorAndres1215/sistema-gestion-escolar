import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../core/auth/service/auth.service';
import { ActivatedRoute, Router } from '@angular/router';
import { LoginRequest } from '../../../core/auth/models/login-response';
import { firstValueFrom } from 'rxjs';
import { ROLES } from '../../../core/auth/constants/roles';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { Button } from '../../../shared/ui/button/button';

@Component({
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatIconModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    Button
],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  private readonly router = inject(Router);
  private readonly authService = inject(AuthService);

  private readonly formBuilder = inject(FormBuilder);

  readonly hidePassword = signal(true);
  readonly logoUrl = signal<string | null>(null);
  readonly companyName = signal<string>('');

  readonly loginForm = this.formBuilder.group({
    login: ['', Validators.required],
    password: ['', Validators.required],
  });

  togglePassword(): void {
    this.hidePassword.update((value) => !value);
  }

  get inicial(): string {
    return this.companyName()?.charAt(0).toUpperCase() ?? '';
  }

  async operar(): Promise<void> {
    /*   if (!this.formValidationService.validate(this.loginForm)) {
    return;
  }
*/

    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      return;
    }

    const login: LoginRequest = {
      usernameOrEmail: this.loginForm.value.login!,
      password: this.loginForm.value.password!,
    };

    try {
      const authResponse = await firstValueFrom(this.authService.login(login));

      console.log('Inicio de sesión exitoso.');
      console.log('Respuesta de autenticación:', authResponse);

      this.authService.clearCurrentUser();

      const user = authResponse.usuario;

      if (!user?.roles || user.roles.size === 0) {
        //  this.alertService.error('El usuario no tiene un rol asignado.');
        console.error('El usuario no tiene un rol asignado.');
        return;
      }

      console.log('Usuario autenticado:', user);
      console.log('Roles:', Array.from(user.roles));

      this.navigateByRole(user.roles);
    } catch (error: unknown) {
      console.error('Error al iniciar sesión:', error);
      //  this.alertService.error(this.httpErrorService.getMessage(error));
    }
  }

  private navigateByRole(roles: Set<string>): void {
    const routes: Record<string, string> = {
      [ROLES.ROLE_ADMIN]: '/admin',
    };

    const role = Array.from(roles)[0];
    const route = routes[role];

    if (!route) {
      return;
    }

    this.router.navigate([route]);
  }

  async ngOnInit(): Promise<void> {
    //   await this.getCompanyLogo();
  }

  /*
  async getCompanyLogo(): Promise<void> {
    const company = await firstValueFrom(this.companyService.findByCode('COMSANANDRES'));

    const logoUrl = this.fileService.getFileUrl(company.logoUrl);

    this.logoUrl.set(logoUrl);

    this.companyName.set(company.name);
  }
*/

  forgotPassword(): void {
    this.router.navigate(['/auth/olvidar-contrasena']);
  }
}
