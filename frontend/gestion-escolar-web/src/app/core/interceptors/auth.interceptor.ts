
import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import {
  BehaviorSubject,
  catchError,
  filter,
  finalize,
  switchMap,
  take,
  throwError,
} from 'rxjs';
import { AuthService } from '../../features/auth/services/auth.service';

let isRefreshing = false;

const refreshSubject = new BehaviorSubject<boolean | null>(null);

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);

  const request = req.clone({
    withCredentials: true,
  });

  return next(request).pipe(
    catchError((error: HttpErrorResponse) => {
      const isUnauthorized = error.status === 401;

      const isAuthEndpoint =
        req.url.includes('/auth/login') ||
        req.url.includes('/auth/refresh') ||
        req.url.includes('/auth/logout');

      if (!isUnauthorized || isAuthEndpoint) {
        return throwError(() => error);
      }

      if (!authService.hasSession()) {
        return throwError(() => error);
      }

      if (!isRefreshing) {
        isRefreshing = true;
        refreshSubject.next(null);

        return authService.refresh().pipe(
          switchMap(() => {
            refreshSubject.next(true);

            return next(request);
          }),
          catchError((refreshError: unknown) => {
            refreshSubject.next(false);

            authService.clearSession();

            return throwError(() => refreshError);
          }),
          finalize(() => {
            isRefreshing = false;
          }),
        );
      }

      return refreshSubject.pipe(
        filter((result) => result !== null),
        take(1),
        switchMap((refreshed) => {
          if (refreshed) {
            return next(request);
          }

          return throwError(() => error);
        }),
      );
    }),
  );
};
