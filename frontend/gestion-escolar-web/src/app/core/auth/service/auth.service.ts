import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { catchError, Observable, of, shareReplay, Subject, tap } from 'rxjs';
import { environment } from '../../../../environments/environment';
import { LoginRequest } from '../models/login-response';
import { TokenResponse } from '../models/token-response';
import { UserResponse } from '../../users/models/user-response';
import { AuthResponse } from '../models/auth-response';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = environment.apiUrl;

  private readonly SESSION_KEY = 'session_started';

  readonly loginStatusSubject = new Subject<boolean>();

  private currentUser$: Observable<UserResponse | null> | null = null;

  login(loginData: LoginRequest): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>(`${this.backendUrl}/auth/login`, loginData, {
        withCredentials: true,
      })
      .pipe(
        tap(() => {
          sessionStorage.setItem(this.SESSION_KEY, 'true');
          this.clearCurrentUser();
        }),
      );
  }

  refresh(): Observable<TokenResponse> {
    return this.http.post<TokenResponse>(
      `${this.backendUrl}/auth/refresh`,
      {},
      { withCredentials: true },
    );
  }

  hasSession(): boolean {
    return sessionStorage.getItem(this.SESSION_KEY) === 'true';
  }

  clearSession(): void {
    sessionStorage.removeItem(this.SESSION_KEY);
    this.clearCurrentUser();
    this.loginStatusSubject.next(false);
  }

  getCurrentUser(): Observable<UserResponse | null> {
    if (!this.hasSession()) {
      return of(null);
    }

    if (!this.currentUser$) {
      this.currentUser$ = this.http
        .get<UserResponse>(`${this.backendUrl}/auth/profile`, {
          withCredentials: true,
        })
        .pipe(
          catchError(() => of(null)),
          shareReplay(1),
        );
    }

    return this.currentUser$;
  }
  clearCurrentUser(): void {
    this.currentUser$ = null;
  }

  logout(sessionId: number): Observable<void> {
    return this.http
      .post<void>(`${this.backendUrl}/auth/logout/${sessionId}`, {}, { withCredentials: true })
      .pipe(
        tap(() => {
          this.clearSession();
        }),
        catchError(() => {
          this.clearSession();

          return of(void 0);
        }),
      );
  }

  getHomeByRole(role: string): string {
    const map: Record<string, string> = {
      ROLE_ADMIN: '/admin',
      ROLE_GUARDIAN: '/guardian',
      ROLE_STAFF: '/staff',
      ROLE_TEACHER: '/teacher',
      ROLE_STUDENT: '/student',
    };

    return map[role] ?? '/';
  }
}
