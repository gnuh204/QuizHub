import { Routes } from '@angular/router';
import { LoginComponent } from "./login/login";
import { RegisterComponent } from "./register/register";
import { EmailConfirmComponent } from "./emailConfirm/confirm";

export const routes: Routes = [
    { path: 'login', component: LoginComponent },
    { path: 'register', component: RegisterComponent },
    {path: 'confirm', component: EmailConfirmComponent}
];
