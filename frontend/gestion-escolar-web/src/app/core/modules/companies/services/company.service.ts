import { HttpClient } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CompanyResponse } from '../models/company.model';

@Service()
export class CompanyService {
  private readonly http = inject(HttpClient);
  private readonly backendUrl = environment.apiUrl;

  findByCode(code: string): Observable<CompanyResponse> {
    return this.http.get<CompanyResponse>(`${this.backendUrl}/companies/code/${code}`);
  }

  findById(id: number): Observable<CompanyResponse> {
    return this.http.get<CompanyResponse>(`${this.backendUrl}/companies/${id}`);
  }
}
