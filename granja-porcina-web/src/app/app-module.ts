import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { Dashboard } from './components/dashboard/dashboard';
import { Cerdos } from './components/cerdos/cerdos';
import { Aretes } from './components/aretes/aretes';
import { Reproduccion } from './components/reproduccion/reproduccion';
import { Vacunas } from './components/vacunas/vacunas';

@NgModule({
  declarations: [App, Dashboard, Cerdos, Aretes, Reproduccion, Vacunas],
  imports: [BrowserModule, AppRoutingModule, HttpClientModule, FormsModule],
  providers: [],
  bootstrap: [App],
})
export class AppModule {}
