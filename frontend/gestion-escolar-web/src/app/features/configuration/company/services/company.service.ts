import { HttpClient } from '@angular/common/http';
import { Service, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../../../environments/environment';
import { CompanyResponse } from '../../../../features/configuration/company/models/company-response.model';
import { CompanyRequest } from '../../../../features/configuration/company/models/company-request.model';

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

  update(id: number, file: File | undefined, company: CompanyRequest): Observable<CompanyResponse> {
    const formData = new FormData();

    if (file) {
      formData.append('file', file);
    }

    formData.append('company', new Blob([JSON.stringify(company)], { type: 'application/json' }));

    return this.http.put<CompanyResponse>(`${this.backendUrl}/companies/${id}`, formData);
  }
}
