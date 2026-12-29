import { Routes } from '@angular/router';

export const CONFIGURATION_ROUTES: Routes = [
  {
    path: 'cambiar-tema',
    loadComponent: () =>
      import('./theme/pages/theme/theme.component').then((m) => m.ThemeComponent),
  },
  {
    path: 'company',
    loadComponent: () =>
      import('./company/pages/company/company.component').then((m) => m.CompanyComponent),
  },
  {
    path: 'ayuda',
    loadComponent: () =>
      import('./help-pages/pages/help-page/help-page.component').then((m) => m.HelpPageComponent),
  },
];
