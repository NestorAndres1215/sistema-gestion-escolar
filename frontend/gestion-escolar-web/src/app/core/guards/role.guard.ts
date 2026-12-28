import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

import { firstValueFrom } from 'rxjs';
import { AuthService } from '../../features/auth/services/auth.service';

export const roleGuard: CanActivateFn = async (route) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  try {
    const user = await firstValueFrom(authService.getCurrentUser());

    if (!user) {
      return router.parseUrl('/auth/login');
    }

    const userRoles = Array.from(user.roles);

    if (userRoles.length === 0) {
      return router.parseUrl('/auth/login');
    }

    const allowedRoles: string[] = route.data?.['roles'] ?? [];

    const hasRole = userRoles.some((role) => allowedRoles.includes(role));

    if (!hasRole) {
      return router.parseUrl('/auth/login');
    }

    return true;
  } catch {
    return router.parseUrl('/auth/login');
  }
};
