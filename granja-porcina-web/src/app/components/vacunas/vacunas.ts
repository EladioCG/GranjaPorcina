import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CatalogoService } from '../../services/catalogo.service';
import { ProtocoloVacunacion, Vacuna } from '../../models/catalogos.model';

@Component({
  selector: 'app-vacunas',
  templateUrl: './vacunas.html',
  standalone: false,
  styleUrl: './vacunas.css'
})
export class Vacunas implements OnInit {
  vacunas: Vacuna[] = [];
  protocolos: ProtocoloVacunacion[] = [];

  formVacuna: Vacuna = { nombreVacuna: '', descripcion: '' };
  editandoId: number | null = null;
  mensajeError = '';

  constructor(
    private catalogoService: CatalogoService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarTodo();
  }

  cargarTodo(): void {
    this.catalogoService.listarVacunas().subscribe(data => {
      this.vacunas = data;
      this.cdr.detectChanges();
    });
    this.catalogoService.listarProtocolos().subscribe(data => {
      this.protocolos = data;
      this.cdr.detectChanges();
    });
  }

  editar(v: Vacuna): void {
    this.editandoId = v.idVacuna || null;
    this.formVacuna = { nombreVacuna: v.nombreVacuna, descripcion: v.descripcion || '' };
    this.mensajeError = '';
  }

  cancelarEdicion(): void {
    this.editandoId = null;
    this.formVacuna = { nombreVacuna: '', descripcion: '' };
    this.mensajeError = '';
  }

  guardar(): void {
    if (!this.formVacuna.nombreVacuna.trim()) return;
    this.mensajeError = '';

    if (this.editandoId) {
      this.catalogoService.actualizarVacuna(this.editandoId, this.formVacuna).subscribe({
        next: () => {
          this.cancelarEdicion();
          this.cargarTodo();
        },
        error: () => this.mensajeError = 'Error al actualizar la vacuna.'
      });
    } else {
      this.catalogoService.crearVacuna(this.formVacuna).subscribe({
        next: () => {
          this.cancelarEdicion();
          this.cargarTodo();
        },
        error: () => this.mensajeError = 'Error al agregar la vacuna (verifica que no esté duplicada).'
      });
    }
  }

  eliminar(v: Vacuna): void {
    if (!v.idVacuna) return;
    if (confirm(`¿Eliminar la vacuna "${v.nombreVacuna}"?`)) {
      this.catalogoService.eliminarVacuna(v.idVacuna).subscribe({
        next: () => this.cargarTodo(),
        error: () => alert('No se puede eliminar esta vacuna porque tiene protocolos o historial de aplicación asociado.')
      });
    }
  }
}
