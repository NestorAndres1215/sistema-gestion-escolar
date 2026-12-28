import { inject, Service } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MenuResponse } from '../models/menu-response.model';
import { environment } from '../../../../../environments/environment';

@Service()
export class MenuService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = `${environment.apiUrl}/menu`;

  findAllWithChildren(roles: string[]): Observable<MenuResponse[]> {
    let params = new HttpParams();

    roles.forEach((role) => {
      params = params.append('roles', role);
    });

    return this.http.get<MenuResponse[]>(this.backendUrl, { params });
  }
}
