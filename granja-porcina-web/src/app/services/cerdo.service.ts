import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cerdo, CerdoRequest, HistorialVacuna } from '../models/granja.model';

@Injectable({
  providedIn: 'root'
})
export class CerdoService {
  private apiUrl = 'http://localhost:8085/api/cerdos';

  constructor(private http: HttpClient) {}

  listarTodos(): Observable<Cerdo[]> {
    return this.http.get<Cerdo[]>(this.apiUrl);
  }

  listarMadres(): Observable<Cerdo[]> {
    return this.http.get<Cerdo[]>(`${this.apiUrl}/madres`);
  }

  listarSinArete(): Observable<Cerdo[]> {
    return this.http.get<Cerdo[]>(`${this.apiUrl}/sin-arete`);
  }

  crear(dto: CerdoRequest): Observable<Cerdo> {
    return this.http.post<Cerdo>(this.apiUrl, dto);
  }

  actualizar(id: number, dto: CerdoRequest): Observable<Cerdo> {
    return this.http.put<Cerdo>(`${this.apiUrl}/${id}`, dto);
  }

  asignarArete(id: number, codigoArete: string): Observable<Cerdo> {
    return this.http.patch<Cerdo>(`${this.apiUrl}/${id}/arete`, { codigoArete });
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  obtenerHistorialVacunas(id: number): Observable<HistorialVacuna[]> {
    return this.http.get<HistorialVacuna[]>(`${this.apiUrl}/${id}/vacunas`);
  }
}
