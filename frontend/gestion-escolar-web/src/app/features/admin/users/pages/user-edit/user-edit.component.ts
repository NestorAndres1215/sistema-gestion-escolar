import { Component, OnInit, inject, signal } from '@angular/core';
import {
  FormBuilder,
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { ActivatedRoute, Router } from '@angular/router';

import { UserService } from '../../services/user.service';
import { FormValidationService } from '../../../../../core/services/form-validation.service';
import { AlertService } from '../../../../../core/services/alert.service';
import { HttpErrorService } from '../../../../../core/services/http-error.service';
import { ROLES } from '../../../../../core/constants/roles';

import { UpdateUserRequest, UserEditForm } from '../../models/update-user-request.model';
import { UserResponse } from '../../models/user-response.model';

import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';
import { ButtonComponent } from '../../../../../shared/ui/button/button.component';

import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';

@Component({
  imports: [
    PageHeaderComponent,
    ButtonComponent,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
  ],
  selector: 'app-user-edit',
  styleUrl: './user-edit.component.css',
  templateUrl: './user-edit.component.html',
})
export class UserEditComponent implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  private readonly userService = inject(UserService);
  private readonly formValidationService = inject(FormValidationService);
  private readonly alertService = inject(AlertService);
  private readonly httpErrorService = inject(HttpErrorService);

  readonly user = signal<UserResponse | null>(null);
  readonly isSubmitting = signal(false);

  readonly icon = 'edit';
  readonly title = 'Editar usuario';
  readonly subtitle = 'Modifica la información personal del usuario.';

  userId!: number;

  readonly editForm: FormGroup<UserEditForm> = this.fb.group({
    username: this.fb.nonNullable.control('', [Validators.required]),
    email: this.fb.nonNullable.control('', [Validators.required, Validators.email]),
  });

  async ngOnInit(): Promise<void> {
    this.userId = Number(this.route.snapshot.paramMap.get('id'));

    await this.loadUser();
  }

  private async loadUser(): Promise<void> {
    try {
      const user = await firstValueFrom(this.userService.findById(this.userId));

      this.editForm.patchValue({
        username: user.username,
        email: user.email,
      });

      this.user.set(user);
    } catch (error: unknown) {
      this.alertService.error(this.httpErrorService.getMessage(error));
    }
  }

  cancelar(): void {
    this.router.navigate(['/admin/usuarios/listar']);
  }

  async operar(): Promise<void> {
    if (this.isSubmitting() || !this.formValidationService.validate(this.editForm)) {
      return;
    }

    this.isSubmitting.set(true);

    const payload: UpdateUserRequest = {
      username: this.editForm.controls.username.value,
      email: this.editForm.controls.email.value,
      role: ROLES.ROLE_ADMIN,
    };

    try {
      await firstValueFrom(
        this.userService.update(this.userId, payload.email, payload.username, payload.role),
      );

      this.alertService.success(
        'Administrador actualizado',
        'Los datos del administrador se actualizaron correctamente.',
      );

      await this.router.navigate(['/admin/usuarios/listar']);
    } catch (error: unknown) {
      this.alertService.error(this.httpErrorService.getMessage(error));
    } finally {
      this.isSubmitting.set(false);
    }
  }
}
