import { Component, signal } from '@angular/core';
import { PageHeaderComponent } from '../../../shared/ui/page-header/page-header.component';

@Component({
  imports: [PageHeaderComponent],
  selector: 'app-admin-dashboard',
  styleUrl: './admin-dashboard.component.css',
  templateUrl: './admin-dashboard.component.html',
})
export class AdminDashboardComponent {
  readonly icon = 'dashboard';
  readonly title = 'Dashboard';
  readonly subtitle = 'Resumen general del sistema';

  readonly userName = signal('');
}
