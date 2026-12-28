import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CerdoService } from '../../services/cerdo.service';
import { CatalogoService } from '../../services/catalogo.service';
import { Cerdo, CerdoRequest, HistorialVacuna } from '../../models/granja.model';
import { Raza } from '../../models/catalogos.model';
import { App } from '../../app';

@Component({
  selector: 'app-cerdos',
  templateUrl: './cerdos.html',
  standalone: false,
  styleUrl: './cerdos.css'
})
export class Cerdos implements OnInit {
  cerdos: Cerdo[] = [];
  razas: Raza[] = [];
  filtroTexto = '';
  filtroGenero = '';

  // Control del formulario (Crear / Editar)
  mostrarFormulario = false;
  editandoId: number | null = null;
  formCerdo: CerdoRequest = this.nuevoFormularioVacio();

  // Control de Hoja de Vida (Historial de Vacunas)
  cerdoSeleccionadoHistorial: Cerdo | null = null;
  historialVacunas: HistorialVacuna[] = [];

  mensajeError = '';

  constructor(
    private cerdoService: CerdoService,
    private catalogoService: CatalogoService,
    private appComponent: App,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarCerdos();
    this.catalogoService.listarRazas().subscribe(data => {
      this.razas = data;
      this.cdr.detectChanges();
    });
  }

  nuevoFormularioVacio(): CerdoRequest {
    return {
      codigoArete: '',
      genero: 'HEMBRA',
      fechaNacimiento: new Date().toISOString().split('T')[0],
      estado: 'ACTIVO',
      idRaza: 1
    };
  }

  cargarCerdos(): void {
    this.cerdoService.listarTodos().subscribe(data => {
      this.cerdos = data;
      this.cdr.detectChanges();
    });
  }

  get cerdosFiltrados(): Cerdo[] {
    return this.cerdos.filter(c => {
      const coincideTexto = !this.filtroTexto ||
        (c.codigoArete && c.codigoArete.toLowerCase().includes(this.filtroTexto.toLowerCase())) ||
        c.idCerdo.toString().includes(this.filtroTexto);
      const coincideGenero = !this.filtroGenero || c.genero === this.filtroGenero;
      return coincideTexto && coincideGenero;
    });
  }

  abrirNuevo(): void {
    this.editandoId = null;
    this.formCerdo = this.nuevoFormularioVacio();
    if (this.razas.length > 0 && this.razas[0].idRaza) {
      this.formCerdo.idRaza = this.razas[0].idRaza;
    }
    this.mensajeError = '';
    this.mostrarFormulario = true;
  }

  abrirEditar(cerdo: Cerdo): void {
    this.editandoId = cerdo.idCerdo;
    this.formCerdo = {
      codigoArete: cerdo.codigoArete || '',
      genero: cerdo.genero,
      fechaNacimiento: cerdo.fechaNacimiento,
      estado: cerdo.estado,
      idRaza: cerdo.raza.idRaza || 1
    };
    this.mensajeError = '';
    this.mostrarFormulario = true;
  }

  guardarCerdo(): void {
    this.mensajeError = '';
    if (this.editandoId) {
      this.cerdoService.actualizar(this.editandoId, this.formCerdo).subscribe({
        next: () => {
          this.mostrarFormulario = false;
          this.cargarCerdos();
          this.appComponent.actualizarContadorAretes();
        },
        error: (err) => {
          this.mensajeError = err.error?.message || 'Error al actualizar el cerdo.';
          this.cdr.detectChanges();
        }
      });
    } else {
      this.cerdoService.crear(this.formCerdo).subscribe({
        next: () => {
          this.mostrarFormulario = false;
          this.cargarCerdos();
          this.appComponent.actualizarContadorAretes();
        },
        error: (err) => {
          this.mensajeError = err.error?.message || 'Error al registrar el cerdo.';
          this.cdr.detectChanges();
        }
      });
    }
  }

  eliminarCerdo(cerdo: Cerdo): void {
    const nombre = cerdo.codigoArete || `ID #${cerdo.idCerdo}`;
    if (confirm(`¿Seguro que deseas eliminar el registro del cerdo ${nombre}?`)) {
      this.cerdoService.eliminar(cerdo.idCerdo).subscribe({
        next: () => {
          this.cargarCerdos();
          this.appComponent.actualizarContadorAretes();
        },
        error: () => alert('No se puede eliminar este cerdo porque tiene historial de partos o vacunas asociado. Puedes cambiar su estado a VENDIDO o FALLECIDO.')
      });
    }
  }

  verHistorial(cerdo: Cerdo): void {
    this.cerdoSeleccionadoHistorial = cerdo;
    this.cerdoService.obtenerHistorialVacunas(cerdo.idCerdo).subscribe(data => {
      this.historialVacunas = data;
      this.cdr.detectChanges();
    });
  }

  cerrarHistorial(): void {
    this.cerdoSeleccionadoHistorial = null;
    this.historialVacunas = [];
  }
}

