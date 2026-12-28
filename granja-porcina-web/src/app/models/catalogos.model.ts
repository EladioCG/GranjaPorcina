export interface Raza {
  idRaza?: number;
  nombreRaza: string;
}

export interface Vacuna {
  idVacuna?: number;
  nombreVacuna: string;
  descripcion?: string;
}

export interface ProtocoloVacunacion {
  idProtocolo: number;
  vacuna: Vacuna;
  eventoDisparador: 'NACIMIENTO' | 'MONTA' | 'PARTO';
  diasDespues: number;
  numeroDosis: number;
  aplicaA: 'LECHON' | 'CERDA_MADRE';
  descripcionRegla: string;
}
