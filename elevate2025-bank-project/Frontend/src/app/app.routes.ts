
import { Routes } from '@angular/router';
import { SignUp } from './components/sign-up/sign-up';
import { NewAccount } from './components/new-account/new-account';
import { Login } from './components/login/login';
import { Dashboard } from './components/dashboard/dashboard';

export const routes: Routes = [
  { path: 'login', component: Login },
  { path: 'signup', component: SignUp },
  { path: 'newaccount', component: NewAccount },
  { path: 'dashboard', component: Dashboard },
  { path: '', redirectTo: 'login', pathMatch: 'full' }
];