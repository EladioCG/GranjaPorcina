import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { IniciarMontaRequest, Parto, RegistrarPartoRequest } from '../models/granja.model';

@Injectable({
  providedIn: 'root'
})
export class PartoService {
  private apiUrl = 'http://localhost:8085/api/partos';

  constructor(private http: HttpClient) {}

  listarTodos(): Observable<Parto[]> {
    return this.http.get<Parto[]>(this.apiUrl);
  }

  listarEnGestacion(): Observable<Parto[]> {
    return this.http.get<Parto[]>(`${this.apiUrl}/gestacion`);
  }

  iniciarMonta(dto: IniciarMontaRequest): Observable<Parto> {
    return this.http.post<Parto>(`${this.apiUrl}/monta`, dto);
  }

  registrarParto(idParto: number, dto: RegistrarPartoRequest): Observable<Parto> {
    return this.http.put<Parto>(`${this.apiUrl}/${idParto}/registrar-parto`, dto);
  }

  marcarDestetado(idParto: number): Observable<Parto> {
    return this.http.patch<Parto>(`${this.apiUrl}/${idParto}/destetar`, {});
  }
}
