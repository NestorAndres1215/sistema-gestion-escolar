import { Routes } from '@angular/router';

export const ADMIN_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('../admin/admin-dashboard/admin-dashboard.component').then(
        (m) => m.AdminDashboardComponent,
      ),
  },

  {
    path: 'usuarios',
    loadChildren: () => import('./users/user.routes').then((m) => m.USERS_ROUTES),
  },
];
