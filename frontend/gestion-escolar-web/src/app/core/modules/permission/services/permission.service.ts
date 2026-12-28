import { inject, Injectable, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { PermissionRequest } from '../models/permission-request.model';
import { PermissionResponse } from '../models/permission-response.model';

@Service()
export class PermissionService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = `${environment.apiUrl}/permissions`;

  create(request: PermissionRequest): Observable<PermissionResponse> {
    return this.http.post<PermissionResponse>(this.backendUrl, request, { withCredentials: true });
  }

  findAll(): Observable<PermissionResponse[]> {
    return this.http.get<PermissionResponse[]>(this.backendUrl, { withCredentials: true });
  }

  findById(id: number): Observable<PermissionResponse> {
    return this.http.get<PermissionResponse>(`${this.backendUrl}/${id}`, { withCredentials: true });
  }

  update(id: number, request: PermissionRequest): Observable<PermissionResponse> {
    return this.http.put<PermissionResponse>(`${this.backendUrl}/${id}`, request, {
      withCredentials: true,
    });
  }

  findByModule(module: string): Observable<PermissionResponse[]> {
    return this.http.get<PermissionResponse[]>(`${this.backendUrl}/module/${module}`, {
      withCredentials: true,
    });
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.backendUrl}/${id}`, { withCredentials: true });
  }
}
