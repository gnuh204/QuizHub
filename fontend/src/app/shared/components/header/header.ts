import { Component, signal } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [RouterLink, CommonModule],
  templateUrl: './header.html',
  styleUrl: './header.css'
})
export class HeaderComponent {
  isLoggedIn = signal(false); 

  constructor(private authService: AuthService, private router: Router) { 
    this.isLoggedIn.set(this.authService.isLoggedIn()); 
    
    this.router.events.subscribe(() => {
        this.isLoggedIn.set(this.authService.isLoggedIn());
    });
  }
 
  onSearch(arg0: string) {
    console.log('Searching for:', arg0);
  }

  onLogout(): void { 
    this.authService.logout();
    this.isLoggedIn.set(false);
  } 
}