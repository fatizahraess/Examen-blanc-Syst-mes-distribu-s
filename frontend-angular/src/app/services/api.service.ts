import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  constructor(private http: HttpClient) {}

  getAll(resource: string) {
    return this.http.get<any[]>(`/queries/${resource}`);
  }

  create(resource: string, data: any) {
    return this.http.post(`/commands/${resource}`, data, {
      responseType: 'text'
    });
  }

  update(resource: string, id: string, data: any) {
    return this.http.put(`/commands/${resource}/${id}`, data);
  }

  delete(resource: string, id: string) {
    return this.http.delete(`/commands/${resource}/${id}`);
  }

  updateOrderStatus(id: string, status: string) {
    return this.http.put(`/commands/orders/${id}/status`, {
      status
    });
  }
}
