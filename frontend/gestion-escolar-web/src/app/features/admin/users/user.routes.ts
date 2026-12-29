import { Routes } from '@angular/router';

export const USERS_ROUTES: Routes = [
  {
    path: 'listar',
    loadComponent: () =>
      import('./pages/user-list/user-list.component').then((m) => m.UserListComponent),
  },
  {
    path: 'registro',
    loadComponent: () =>
      import('./pages/user-create/user-create.component').then((m) => m.UserCreateComponent),
  },
  {
    path: 'busqueda-avanzada',
    loadComponent: () =>
      import('./pages/user-advanced-search/user-advanced-search.component').then(
        (m) => m.UserAdvancedSearchComponent,
      ),
  },
  {
    path: 'cambio-masivo-estado',
    loadComponent: () =>
      import('./pages/user-bulk-update/user-bulk-update.component').then(
        (m) => m.UserBulkUpdateComponent,
      ),
  },
  {
    path: ':id/edit',
    loadComponent: () =>
      import('./pages/user-edit/user-edit.component').then((m) => m.UserEditComponent),
  },
  {
    path: ':id',
    loadComponent: () =>
      import('./pages/user-detail/user-detail.component').then((m) => m.UserDetailComponent),
  },
];
