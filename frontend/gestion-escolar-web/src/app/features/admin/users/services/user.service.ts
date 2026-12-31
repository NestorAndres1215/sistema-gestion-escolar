import { inject, Injectable, Service } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

import { UserResponse } from '../../../../features/admin/users/models/user-response.model';
import { PasswordRequest } from '../../../../features/auth/models/password-request.model';
import { environment } from '../../../../../environments/environment';
import { PageResponse } from '../../../../core/models/page-response.model';

@Service()
export class UserService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = `${environment.apiUrl}/users`;

  getByStatus(
    status: string,
    page: number = 0,
    size: number = 10,
    search?: string,
  ): Observable<PageResponse<UserResponse>> {
    let params = new HttpParams().set('status', status).set('page', page).set('size', size);

    if (search) {
      params = params.set('search', search);
    }

    return this.http.get<PageResponse<UserResponse>>(`${this.backendUrl}/users`, { params });
  }

  search(search?: string): Observable<UserResponse[]> {
    let params = new HttpParams();

    if (search) {
      params = params.set('search', search);
    }

    return this.http.get<UserResponse[]>(`${this.backendUrl}/users/search`, { params });
  }

  save(email: string, username: string, password: string, role: string): Observable<UserResponse> {
    return this.http.post<UserResponse>(this.backendUrl, null, {
      params: { email, username, password, role },
      withCredentials: true,
    });
  }

  update(id: number, email: string, username: string, role: string): Observable<UserResponse> {
    return this.http.put<UserResponse>(`${this.backendUrl}/${id}`, null, {
      params: { email, username, role },
      withCredentials: true,
    });
  }

  findByEmail(email: string): Observable<UserResponse> {
    return this.http.get<UserResponse>(`${this.backendUrl}/email/${email}`, {
      withCredentials: true,
    });
  }

  findById(id: number): Observable<UserResponse> {
    return this.http.get<UserResponse>(`${this.backendUrl}/${id}`, { withCredentials: true });
  }

  changePassword(id: number, request: PasswordRequest): Observable<UserResponse> {
    return this.http.patch<UserResponse>(`${this.backendUrl}/${id}/password`, request, {
      withCredentials: true,
    });
  }

  activate(id: number): Observable<void> {
    return this.http.patch<void>(`${this.backendUrl}/${id}/activate`, null, {
      withCredentials: true,
    });
  }

  deactivate(id: number): Observable<void> {
    return this.http.patch<void>(`${this.backendUrl}/${id}/deactivate`, null, {
      withCredentials: true,
    });
  }
}
