import { Routes } from '@angular/router';
import { noAuthGuard } from '../../core/guards/no-auth.guard';
import { LoginComponent } from './pages/login/login.component';

export const AUTHENTICATION_ROUTES: Routes = [
  {
    path: 'login',
    canActivate: [noAuthGuard],
    component: LoginComponent,
  },
];
