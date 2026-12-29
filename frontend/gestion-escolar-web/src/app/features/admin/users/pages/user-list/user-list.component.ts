import { Component } from '@angular/core';
import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';

@Component({
  imports: [PageHeaderComponent],
  selector: 'app-user-list',
  styleUrl: './user-list.component.css',
  templateUrl: './user-list.component.html',
})
export class UserListComponent {

  readonly icon = 'manage_accounts';
  readonly title = 'Gestión de usuarios';
  readonly subtitle = 'Búsqueda, filtros y administración de usuarios del sistema';

}
