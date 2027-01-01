import { Component, inject, signal } from '@angular/core';
import { UserResponse } from '../../models/user-response.model';
import { ActivatedRoute } from '@angular/router';
import { firstValueFrom } from 'rxjs';
import { UserService } from '../../services/user.service';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';

@Component({
  imports: [MatIconModule, CommonModule, PageHeaderComponent],
  selector: 'app-user-detail',
  styleUrl: './user-detail.component.css',
  templateUrl: './user-detail.component.html',
})
export class UserDetailComponent {
  private readonly route = inject(ActivatedRoute);
  private readonly userService = inject(UserService);
  readonly user = signal<UserResponse | null>(null);
  readonly logoPreview = signal<string | null>(null);
  readonly icon = 'contact_page';
  readonly title = 'Detalle del usuario';
  readonly subtitle = 'Consulta la información personal y los datos de la cuenta del usuario.';

  readonly editMode = signal(false);
  readonly userId = signal<number>(0);

  async ngOnInit(): Promise<void> {
    this.userId.set(Number(this.route.snapshot.paramMap.get('id')));

    await this.loadUsers();
  }

  async loadUsers(): Promise<void> {
    const admin = await firstValueFrom(this.userService.findById(this.userId()));
    this.user.set(admin);
  }

  get inicial(): string {
    return this.user()?.username?.charAt(0).toUpperCase() ?? '';
  }

  toggleEdit(): void {
    this.editMode.set(true);
  }

  cancelar(): void {
    this.editMode.set(false);
  }

  get rolesText(): string {
    return Array.from(this.user()?.roles ?? []).join(', ');
  }
}
