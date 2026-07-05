import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { RegisterComponent } from './register/register.component';
import { HomeComponent } from './home/home.component';
import { ListingsComponent } from './listings/listings.component';
import { AddNoteComponent } from './add-note/add-note.component';
import { RouteguardGuard } from './routeguard.guard';

const routes: Routes = [
  {
    component:LoginComponent ,
    path:'Login'
  },
  {
    component:RegisterComponent ,
    path:'Register'
  },
  {
    component:HomeComponent,
    path:''
  },
  {
    component:ListingsComponent,
    canActivate :[RouteguardGuard],
    path:'Listings'
  },
  {
    component:AddNoteComponent,
    canActivate :[RouteguardGuard],
    path:'add'
  }
  
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
