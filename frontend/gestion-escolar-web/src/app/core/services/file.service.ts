import { inject, Service } from '@angular/core';
import { environment } from '../../../environments/environment';
import { HttpClient, HttpParams } from '@angular/common/http';

@Service()
export class FileService {
  private readonly baseUrl = environment.apiUrl;
  private readonly http = inject(HttpClient);

  preview(storageKey: string, fileName: string) {
    const params = new HttpParams().set('storageKey', storageKey).set('fileName', fileName);

    return this.http.get(`${this.baseUrl}/files/preview`, {
      params,
      responseType: 'blob',
    });
  }

  download(storageKey: string, fileName: string) {
    const params = new HttpParams().set('storageKey', storageKey).set('fileName', fileName);

    return this.http.get(`${this.baseUrl}/files/download`, {
      params,
      responseType: 'blob',
    });
  }
}
