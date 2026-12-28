import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Dashboard } from './components/dashboard/dashboard';
import { Cerdos } from './components/cerdos/cerdos';
import { Aretes } from './components/aretes/aretes';
import { Reproduccion } from './components/reproduccion/reproduccion';
import { Vacunas } from './components/vacunas/vacunas';

const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: Dashboard },
  { path: 'cerdos', component: Cerdos },
  { path: 'aretes', component: Aretes },
  { path: 'reproduccion', component: Reproduccion },
  { path: 'vacunas', component: Vacunas },
  { path: '**', redirectTo: 'dashboard' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
