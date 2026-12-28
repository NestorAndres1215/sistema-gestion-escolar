import { Routes } from '@angular/router';

export const CONFIGURATION_ROUTES: Routes = [
  {
    path: 'cambiar-tema',
    loadComponent: () => import('./theme/theme').then((m) => m.Theme),
  },
  {
    path: 'company',
    loadComponent: () => import('./companies/companies').then((m) => m.Companies),
  },
];
