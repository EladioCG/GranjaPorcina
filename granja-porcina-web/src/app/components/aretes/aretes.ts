import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CerdoService } from '../../services/cerdo.service';
import { Cerdo } from '../../models/granja.model';
import { App } from '../../app';

@Component({
  selector: 'app-aretes',
  templateUrl: './aretes.html',
  standalone: false,
  styleUrl: './aretes.css'
})
export class Aretes implements OnInit {
  cerdosSinArete: Cerdo[] = [];
  aretesIngresados: { [idCerdo: number]: string } = {};
  mensajeExito = '';
  mensajeError = '';

  constructor(
    private cerdoService: CerdoService,
    private appComponent: App,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarPendientes();
  }

  cargarPendientes(): void {
    this.cerdoService.listarSinArete().subscribe({
      next: (data) => {
        this.cerdosSinArete = data;
        this.cdr.detectChanges();
      }
    });
  }

  asignar(idCerdo: number): void {
    const codigo = this.aretesIngresados[idCerdo];
    if (!codigo || !codigo.trim()) {
      this.mensajeError = 'Por favor escribe un código de arete válido.';
      return;
    }

    this.mensajeError = '';
    this.cerdoService.asignarArete(idCerdo, codigo).subscribe({
      next: (cerdoActualizado) => {
        this.mensajeExito = `Arete ${cerdoActualizado.codigoArete} asignado correctamente.`;
        delete this.aretesIngresados[idCerdo];
        this.cargarPendientes();
        this.appComponent.actualizarContadorAretes(); // Actualiza el badge del menú lateral
        setTimeout(() => {
          this.mensajeExito = '';
          this.cdr.detectChanges();
        }, 3000);
      },
      error: (err) => {
        this.mensajeError = err.error?.message || 'Error al asignar el arete (verifica que no esté duplicado).';
        this.cdr.detectChanges();
      }
    });
  }
}

