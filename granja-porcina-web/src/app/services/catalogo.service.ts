import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProtocoloVacunacion, Raza, Vacuna } from '../models/catalogos.model';

@Injectable({
  providedIn: 'root'
})
export class CatalogoService {
  private apiUrl = 'http://localhost:8085/api/catalogos';

  constructor(private http: HttpClient) {}

  listarRazas(): Observable<Raza[]> {
    return this.http.get<Raza[]>(`${this.apiUrl}/razas`);
  }

  crearRaza(raza: Raza): Observable<Raza> {
    return this.http.post<Raza>(`${this.apiUrl}/razas`, raza);
  }

  listarVacunas(): Observable<Vacuna[]> {
    return this.http.get<Vacuna[]>(`${this.apiUrl}/vacunas`);
  }

  crearVacuna(vacuna: Vacuna): Observable<Vacuna> {
    return this.http.post<Vacuna>(`${this.apiUrl}/vacunas`, vacuna);
  }

  actualizarVacuna(id: number, vacuna: Vacuna): Observable<Vacuna> {
    return this.http.put<Vacuna>(`${this.apiUrl}/vacunas/${id}`, vacuna);
  }

  eliminarVacuna(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/vacunas/${id}`);
  }

  listarProtocolos(): Observable<ProtocoloVacunacion[]> {
    return this.http.get<ProtocoloVacunacion[]>(`${this.apiUrl}/protocolos`);
  }

  listarProtocolosLechones(): Observable<ProtocoloVacunacion[]> {
    return this.http.get<ProtocoloVacunacion[]>(`${this.apiUrl}/protocolos/lechones`);
  }
}
