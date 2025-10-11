// src/app/app.ts
import { Component, signal } from '@angular/core'; // Thêm import 'signal'
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  // Sử dụng signal để định nghĩa title
  title = signal('fontend'); 
}