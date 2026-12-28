import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { PartoService } from '../../services/parto.service';
import { CerdoService } from '../../services/cerdo.service';
import { CatalogoService } from '../../services/catalogo.service';
import { Cerdo, IniciarMontaRequest, Parto, RegistrarPartoRequest } from '../../models/granja.model';
import { ProtocoloVacunacion, Raza } from '../../models/catalogos.model';
import { App } from '../../app';

@Component({
  selector: 'app-reproduccion',
  templateUrl: './reproduccion.html',
  standalone: false,
  styleUrl: './reproduccion.css'
})
export class Reproduccion implements OnInit {
  tabActiva: 'MONTA' | 'PARTO' = 'MONTA';

  // Catálogos y listas
  cerdasMadres: Cerdo[] = [];
  razas: Raza[] = [];
  partosEnGestacion: Parto[] = [];
  todosLosPartos: Parto[] = [];
  protocolosLechones: ProtocoloVacunacion[] = [];

  // Formulario 1: Iniciar Monta
  formMonta: IniciarMontaRequest = {
    idCerda: 0,
    fechaMonta: new Date().toISOString().split('T')[0],
    idRazaCrias: 1
  };

  // Formulario 2: Definir Parto
  idPartoSeleccionado: number = 0;
  formParto: RegistrarPartoRequest = {
    fechaParto: new Date().toISOString().split('T')[0],
    cantidadMachos: 0,
    cantidadHembras: 0,
    protocolosSeleccionados: []
  };
  seleccionProtocolos: { [idProtocolo: number]: boolean } = {};

  mensajeExito = '';
  mensajeError = '';

  constructor(
    private partoService: PartoService,
    private cerdoService: CerdoService,
    private catalogoService: CatalogoService,
    private appComponent: App,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarDatosIniciales();
  }

  cargarDatosIniciales(): void {
    this.cerdoService.listarMadres().subscribe(data => {
      this.cerdasMadres = data;
      if (data.length > 0 && !this.formMonta.idCerda) {
        this.formMonta.idCerda = data[0].idCerdo;
      }
      this.cdr.detectChanges();
    });

    this.catalogoService.listarRazas().subscribe(data => {
      this.razas = data;
      if (data.length > 0 && data[0].idRaza) {
        this.formMonta.idRazaCrias = data[0].idRaza;
      }
      this.cdr.detectChanges();
    });

    this.catalogoService.listarProtocolosLechones().subscribe(data => {
      this.protocolosLechones = data;
      // Por defecto marcamos todos para facilitar al usuario, pero puede desmarcar los que quiera
      data.forEach(p => this.seleccionProtocolos[p.idProtocolo] = true);
      this.cdr.detectChanges();
    });

    this.recargarPartos();
  }

  recargarPartos(): void {
    this.partoService.listarEnGestacion().subscribe(data => {
      this.partosEnGestacion = data;
      if (data.length > 0) {
        this.idPartoSeleccionado = data[0].idParto;
      } else {
        this.idPartoSeleccionado = 0;
      }
      this.cdr.detectChanges();
    });

    this.partoService.listarTodos().subscribe(data => {
      this.todosLosPartos = data;
      this.cdr.detectChanges();
    });
  }

  get fechaDesteteEstimada(): string {
    if (!this.formParto.fechaParto) return '—';
    const fecha = new Date(this.formParto.fechaParto + 'T00:00:00');
    fecha.setDate(fecha.getDate() + 115);
    return fecha.toISOString().split('T')[0];
  }

  guardarMonta(): void {
    this.limpiarMensajes();
    if (!this.formMonta.idCerda) {
      this.mensajeError = 'Selecciona una cerda madre válida.';
      return;
    }

    this.partoService.iniciarMonta(this.formMonta).subscribe({
      next: () => {
        this.mensajeExito = 'Proceso de monta iniciado y vacunas de gestación agendadas.';
        this.recargarPartos();
      },
      error: (err) => {
        this.mensajeError = err.error?.message || 'Error al registrar la monta.';
        this.cdr.detectChanges();
      }
    });
  }

  guardarParto(): void {
    this.limpiarMensajes();
    if (!this.idPartoSeleccionado) {
      this.mensajeError = 'Selecciona un proceso en gestación.';
      return;
    }

    // Recopilar los IDs de las vacunas marcadas con checkbox
    const idsElegidos = Object.keys(this.seleccionProtocolos)
      .map(id => Number(id))
      .filter(id => this.seleccionProtocolos[id]);

    this.formParto.protocolosSeleccionados = idsElegidos;

    this.partoService.registrarParto(this.idPartoSeleccionado, this.formParto).subscribe({
      next: (partoGuardado) => {
        this.mensajeExito = `Parto registrado (${partoGuardado.cantidadParidos} crías creadas sin arete). Fecha de destete: ${partoGuardado.fechaDestete}.`;
        this.formParto.cantidadMachos = 0;
        this.formParto.cantidadHembras = 0;
        this.recargarPartos();
        this.appComponent.actualizarContadorAretes(); // Actualiza el recordatorio del sidebar
      },
      error: (err) => {
        this.mensajeError = err.error?.message || 'Error al registrar el parto.';
        this.cdr.detectChanges();
      }
    });
  }

  marcarDestete(idParto: number): void {
    this.partoService.marcarDestetado(idParto).subscribe({
      next: () => {
        this.mensajeExito = 'Camada marcada como DESTETADA.';
        this.recargarPartos();
      }
    });
  }

  limpiarMensajes(): void {
    this.mensajeExito = '';
    this.mensajeError = '';
  }
}
