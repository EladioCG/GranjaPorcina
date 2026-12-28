import { ProtocoloVacunacion, Raza } from './catalogos.model';

export interface Parto {
  idParto: number;
  cerda?: Cerdo;
  fechaMonta: string;
  fechaParto?: string;
  fechaDestete?: string;
  cantidadParidos: number;
  cantidadMachos: number;
  cantidadHembras: number;
  razaCrias: Raza;
  estadoParto: 'GESTACION' | 'PARIDO' | 'DESTETADO';
}

export interface Cerdo {
  idCerdo: number;
  codigoArete?: string | null;
  estadoArete: 'PENDIENTE' | 'ASIGNADO';
  genero: 'MACHO' | 'HEMBRA';
  fechaNacimiento: string;
  estado: 'ACTIVO' | 'VENDIDO' | 'FALLECIDO';
  raza: Raza;
  partoOrigen?: Parto | null;
}

export interface HistorialVacuna {
  idHistorial: number;
  cerdo: Cerdo;
  protocolo: ProtocoloVacunacion;
  fechaProgramada: string;
  fechaAplicacion?: string | null;
  estado: 'PENDIENTE' | 'APLICADA';
  observaciones?: string | null;
}

export interface DashboardResumen {
  alertasVacunas: HistorialVacuna[];
  cerdosSinArete: Cerdo[];
  proximosDestetes: Parto[];
  totalCerdosActivos: number;
}

export interface CerdoRequest {
  codigoArete?: string | null;
  genero: 'MACHO' | 'HEMBRA';
  fechaNacimiento: string;
  estado: 'ACTIVO' | 'VENDIDO' | 'FALLECIDO';
  idRaza: number;
}

export interface IniciarMontaRequest {
  idCerda: number;
  fechaMonta: string;
  idRazaCrias: number;
}

export interface RegistrarPartoRequest {
  fechaParto: string;
  cantidadMachos: number;
  cantidadHembras: number;
  protocolosSeleccionados: number[];
}
