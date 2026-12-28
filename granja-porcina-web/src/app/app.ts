import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CerdoService } from './services/cerdo.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css'
})
export class App implements OnInit {
  sidebarColapsado = false;
  cantidadSinArete = 0;

  constructor(
    private cerdoService: CerdoService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.actualizarContadorAretes();
  }

  toggleSidebar(): void {
    this.sidebarColapsado = !this.sidebarColapsado;
  }

  actualizarContadorAretes(): void {
    this.cerdoService.listarSinArete().subscribe({
      next: (lista) => {
        this.cantidadSinArete = lista.length;
        this.cdr.detectChanges();
      }
    });
  }
}
