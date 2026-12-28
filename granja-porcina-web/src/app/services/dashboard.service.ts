import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DashboardResumen, HistorialVacuna } from '../models/granja.model';

@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  private apiUrl = 'http://localhost:8085/api/dashboard';

  constructor(private http: HttpClient) {}

  obtenerResumen(): Observable<DashboardResumen> {
    return this.http.get<DashboardResumen>(this.apiUrl);
  }

  aplicarVacuna(idHistorial: number, observaciones?: string): Observable<HistorialVacuna> {
    return this.http.patch<HistorialVacuna>(`${this.apiUrl}/vacunas/${idHistorial}/aplicar`, { observaciones });
  }
}
