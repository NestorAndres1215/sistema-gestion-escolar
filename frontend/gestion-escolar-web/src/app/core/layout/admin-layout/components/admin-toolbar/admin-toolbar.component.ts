import { Component, input, output } from '@angular/core';
import { MatBadgeModule } from '@angular/material/badge';
import { MatMenuModule, MatMenuTrigger } from '@angular/material/menu';
import { MatToolbarModule } from '@angular/material/toolbar';
import { AdminMenuComponent } from '../admin-menu/admin-menu.component';


@Component({
  standalone: true,
  imports: [MatToolbarModule, MatBadgeModule, MatMenuModule, MatMenuTrigger, AdminMenuComponent],
  selector: 'app-admin-toolbar',
  styleUrl: './admin-toolbar.component.css',
  templateUrl: './admin-toolbar.component.html',
})
export class AdminToolbarComponent {
  readonly nameSchool = input('');
  readonly username = input('');
  readonly userRoleName = input('');
  readonly isAdmin = input(false);
  readonly user = input<any | null>(null);
  readonly sidenavOpened = input(false);
  readonly toggleSidenav = output<void>();
}
