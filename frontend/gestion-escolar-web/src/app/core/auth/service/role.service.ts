import { inject, Injectable, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { RoleRequest, RoleResponse } from '../models/role.model';
import { environment } from '../../../../environments/environment';
import { StatusEnum } from '../constants/status.enum';


@Service()
export class RoleService {

  private readonly http = inject(HttpClient);
  private readonly backendUrl = `${environment.apiUrl}/roles`;

  create(request: RoleRequest): Observable<RoleResponse> {
    return this.http.post<RoleResponse>(
      this.backendUrl,
      request,
      { withCredentials: true }
    );
  }

  findAll(): Observable<RoleResponse[]> {
    return this.http.get<RoleResponse[]>(
      this.backendUrl,
      { withCredentials: true }
    );
  }

  findById(id: number): Observable<RoleResponse> {
    return this.http.get<RoleResponse>(
      `${this.backendUrl}/${id}`,
      { withCredentials: true }
    );
  }

  update(id: number, request: RoleRequest): Observable<RoleResponse> {
    return this.http.put<RoleResponse>(
      `${this.backendUrl}/${id}`,
      request,
      { withCredentials: true }
    );
  }

  changeStatus(id: number, status: StatusEnum): Observable<void> {
    return this.http.patch<void>(
      `${this.backendUrl}/${id}/status`,
      null,
      {
        params: { status },
        withCredentials: true
      }
    );
  }

  assignPermissions(id: number, permissionIds: number[]): Observable<RoleResponse> {
    return this.http.patch<RoleResponse>(
      `${this.backendUrl}/${id}/permissions`,
      permissionIds,
      { withCredentials: true }
    );
  }
}