import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class LoginComponent {
  user = { usernameOrEmail: '', password: '' };
  loginError = signal<string>(''); // ✅ dùng signal đúng cách
  showPassword = false;

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit(): void {
    this.loginError.set(''); // ✅ reset lỗi

    this.authService.login(this.user).subscribe({
      next: (response) => {
        if (response.success && response.data?.token) {
          this.authService.saveToken(response.data.token);
          alert('Đăng nhập thành công!');
          this.router.navigate(['/']);
        }
      },
      error: (err) => {
        const message =
          err.error?.message || 'Đăng nhập thất bại. Vui lòng thử lại.';
        this.loginError.set(message); // ✅ signal dùng .set()
        console.error('Lỗi API:', err);
      }
    });
  }
}
