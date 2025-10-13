// app/features/Auth/register/register.ts
import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrls: ['./register.css']
})
export class RegisterComponent {
  user = {
    username: '',
    email: '',
    password: '',
    confirmPassword: ''
  };
  registerError = signal<string>('');
  constructor(
    private authService: AuthService,
    private router: Router
  ) {}
  onSubmit(): void {
    this.registerError.set('');
    if (this.user.password !== this.user.confirmPassword) {
      this.registerError.set('Mật khẩu và xác nhận mật khẩu không khớp!');
      return;
    }
    this.authService.register(this.user).subscribe({
      next: (response) => {
        if (response.success) {
          alert('Đăng ký thành công! Vui lòng đăng nhập.');
          this.authService.setEmailConfirm(this.user.email);
          this.router.navigate(['/confirm']);
      }
    },
      error: (err) => {
        const message = err.error?.message || 'Đã có lỗi xảy ra. Vui lòng thử lại.';
        this.registerError.set(message);
        console.error('Lỗi API:', err);
      }
    });
  }
}
