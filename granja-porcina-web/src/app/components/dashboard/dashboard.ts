import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { DashboardService } from '../../services/dashboard.service';
import { DashboardResumen } from '../../models/granja.model';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.html',
  standalone: false,
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {
  resumen: DashboardResumen | null = null;
  cargando = true;

  constructor(
    private dashboardService: DashboardService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarDatos();
  }

  cargarDatos(): void {
    this.cargando = true;
    this.dashboardService.obtenerResumen().subscribe({
      next: (data) => {
        this.resumen = data;
        this.cargando = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('Error cargando dashboard:', err);
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }

  marcarAplicada(idHistorial: number): void {
    this.dashboardService.aplicarVacuna(idHistorial, 'Aplicada desde Panel Principal').subscribe({
      next: () => this.cargarDatos()
    });
  }

  esAtrasada(fechaProgramada: string): boolean {
    const hoy = new Date().toISOString().split('T')[0];
    return fechaProgramada < hoy;
  }
}
