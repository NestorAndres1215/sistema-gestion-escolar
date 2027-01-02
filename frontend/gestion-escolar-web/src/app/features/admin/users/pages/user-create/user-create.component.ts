import { Component, computed, inject, input, signal } from '@angular/core';
import {
  AbstractControl,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  ValidationErrors,
  Validators,
} from '@angular/forms';
import { Router } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { firstValueFrom } from 'rxjs';

import { ROLES } from '../../../../../core/constants/roles';
import { AlertService } from '../../../../../core/services/alert.service';
import { HttpErrorService } from '../../../../../core/services/http-error.service';
import { ButtonComponent } from '../../../../../shared/ui/button/button.component';
import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';
import { UserService } from '../../services/user.service';
import { UserCreateForm } from '../../models/create-user-request.model';
import { matchPassword } from '../../validators/match-password.validator';

@Component({
  selector: 'app-user-create',
  imports: [
    ReactiveFormsModule,
    MatButtonModule,
    MatFormFieldModule,
    MatIconModule,
    MatInputModule,
    PageHeaderComponent,
    ButtonComponent,
  ],
  templateUrl: './user-create.component.html',
  styleUrl: './user-create.component.css',
})
export class UserCreateComponent {
  private readonly fb = inject(FormBuilder);
  private readonly userService = inject(UserService);
  private readonly alertService = inject(AlertService);
  private readonly httpErrorService = inject(HttpErrorService);
  private readonly router = inject(Router);

  readonly icon = 'person_add';
  readonly title = 'Registrar usuario';
  readonly subtitle = 'Ingrese los datos requeridos para crear una nueva cuenta de usuario.';

  readonly hidePassword = signal(true);
  readonly hideConfirmPassword = signal(true);
  readonly isSubmitting = signal(false);

  readonly registerForm: FormGroup<UserCreateForm> = this.fb.group(
    {
      email: this.fb.nonNullable.control('', [Validators.required, Validators.email]),
      username: this.fb.nonNullable.control('', [Validators.required]),
      password: this.fb.nonNullable.control('', [Validators.required, Validators.minLength(9)]),
      confirmPassword: this.fb.nonNullable.control('', [Validators.required]),
    },
    {
      validators: [matchPassword],
    },
  );

  togglePassword(): void {
    this.hidePassword.update((hidden) => !hidden);
  }

  toggleConfirmPassword(): void {
    this.hideConfirmPassword.update((hidden) => !hidden);
  }

  async operar(): Promise<void> {
    if (this.registerForm.invalid || this.isSubmitting()) {
      this.registerForm.markAllAsTouched();
      return;
    }

    this.isSubmitting.set(true);

    const raw = this.registerForm.getRawValue();

    try {
      await firstValueFrom(
        this.userService.save(raw.email, raw.username, raw.password, ROLES.ROLE_ADMIN),
      );

      this.alertService.success('Administrador registrado');

      await this.router.navigate(['/admin/usuarios/listado-usuario']);
    } catch (error: unknown) {
      this.alertService.error(this.httpErrorService.getMessage(error));
    } finally {
      this.isSubmitting.set(false);
    }
  }

  cancelar(): void {
    this.registerForm.reset();

    this.hidePassword.set(true);
    this.hideConfirmPassword.set(true);
  }
}
