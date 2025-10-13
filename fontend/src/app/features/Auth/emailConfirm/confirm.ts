import { Component, signal, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { Router, RouterLink, ActivatedRoute } from '@angular/router';


@Component({
  selector: 'app-emailConfirm-confirm',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './confirm.html',
  styleUrls: ['./confirm.css']
})

export class EmailConfirmComponent {
  code: string = '';
  confirmError = signal<string>('');
  email: string = '';

  constructor(
    private authService: AuthService,
    private router: Router,
    private activeRouter: ActivatedRoute
  ) {}
  ngOnInit(): void {
    this.email = this.authService['emailConfirm'];
      if (!this.email) {
        this.confirmError.set('Email không tồn tại. Vui lòng đăng ký lại.');
      }

  }

  onSubmit(): void {
    this.confirmError.set('');
    this.authService.confirmEmail(this.email, this.code).subscribe({
      next: (response) => {
        if (response.success) {
          this.confirmError.set('Xác nhận email thành công! Vui lòng đăng nhập.');
          this.router.navigate(['/login']);
        }
        else{
          this.confirmError.set(response.message || 'Đã có lỗi xảy ra. Vui lòng thử lại.');
        }
      },
      error: (err) => {
        const message = err.error?.message || 'Đã có lỗi xảy ra. Vui lòng thử lại.';
        this.confirmError.set(message);
        console.error('Lỗi API:', err);
      }
})
}

}
