import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { firstValueFrom } from 'rxjs';

import { FileService } from '../../../../core/services/file.service';
import { HttpErrorService } from '../../../../core/services/http-error.service';
import { CompanyService } from '../../../configuration/company/services/company.service';
import { LoginRequest } from '../../models/login.model';
import { AuthService } from '../../services/auth.service';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { ButtonComponent } from '../../../../shared/ui/button/button.component';
import { ROLES } from '../../../../core/constants/roles';

@Component({
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatIconModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    ButtonComponent,
  ],
  selector: 'app-login',
  styleUrl: './login.component.css',
  templateUrl: './login.component.html',
})
export class LoginComponent {
  private readonly router = inject(Router);
  private readonly authService = inject(AuthService);
  private readonly companyService = inject(CompanyService);
  private readonly fileService = inject(FileService);
  private readonly formBuilder = inject(FormBuilder);
  private readonly httpErrorService = inject(HttpErrorService);
  readonly hidePassword = signal(true);
  readonly logoUrl = signal<string | null>(null);
  readonly companyName = signal<string>('');
  readonly errorMessage = signal<string>('');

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
    this.errorMessage.set('');

    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();

      if (this.loginForm.get('login')?.hasError('required')) {
        this.errorMessage.set('Ingrese su usuario o correo electrónico.');
        return;
      }

      if (this.loginForm.get('password')?.hasError('required')) {
        this.errorMessage.set('Ingrese su contraseña.');
        return;
      }

      return;
    }

    const login: LoginRequest = {
      usernameOrEmail: this.loginForm.value.login!,
      password: this.loginForm.value.password!,
    };

    try {
      const authResponse = await firstValueFrom(this.authService.login(login));

      this.authService.clearCurrentUser();

      const user = authResponse.usuario;

      if (!user?.roles || user.roles.size === 0) {
        this.errorMessage.set('El usuario no tiene un rol asignado.');
        return;
      }

      this.navigateByRole(user.roles);
    } catch (error: unknown) {
      this.errorMessage.set(this.httpErrorService.getMessage(error));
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
    await this.getCompanyLogo();
  }

  forgotPassword(): void {
    this.router.navigate(['/auth/olvidar-contrasena']);
  }

  async getCompanyLogo(): Promise<void> {
    const company = await firstValueFrom(this.companyService.findByCode('CSM001'));

    this.logoUrl.set(
      URL.createObjectURL(await firstValueFrom(this.fileService.preview(company.logoUrl, ''))),
    );

    this.companyName.set(company.name);
  }
}
