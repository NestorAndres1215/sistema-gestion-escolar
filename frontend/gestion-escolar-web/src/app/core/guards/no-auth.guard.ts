import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { firstValueFrom } from 'rxjs';
import { AuthService } from '../../features/auth/services/auth.service';



export const noAuthGuard: CanActivateFn = async () => {
  const authService = inject(AuthService);
  const router = inject(Router);

  const user = await firstValueFrom(authService.getCurrentUser());

  if (!user || !user.roles || user.roles.size === 0) {
    return true;
  }

  const role = Array.from(user.roles)[0];
  const home = authService.getHomeByRole(role);

  return router.parseUrl(home);
};
