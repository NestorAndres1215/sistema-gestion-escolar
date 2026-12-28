import { inject, Injectable, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { SessionResponse } from '../models/session-response.model';
import { environment } from '../../../../environments/environment';

@Service()
export class SessionService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = `${environment.apiUrl}/sessions`;

  findByUserId(userId: number): Observable<SessionResponse[]> {
    return this.http.get<SessionResponse[]>(`${this.backendUrl}/user/${userId}`, {
      withCredentials: true,
    });
  }

  findById(sessionId: number, userId: number): Observable<SessionResponse> {
    return this.http.get<SessionResponse>(`${this.backendUrl}/${sessionId}/user/${userId}`, {
      withCredentials: true,
    });
  }

  revoke(sessionId: number, userId: number): Observable<void> {
    return this.http.patch<void>(
      `${this.backendUrl}/${sessionId}/user/${userId}/revoke`,
      {},
      { withCredentials: true },
    );
  }

  revokeAll(userId: number): Observable<void> {
    return this.http.patch<void>(
      `${this.backendUrl}/user/${userId}/revoke-all`,
      {},
      { withCredentials: true },
    );
  }

  findByUsername(username: string): Observable<SessionResponse[]> {
    return this.http.get<SessionResponse[]>(`${this.backendUrl}/username/${username}`, {
      withCredentials: true,
    });
  }
}
