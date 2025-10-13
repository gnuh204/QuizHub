import { Injectable,PLATFORM_ID, Inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Router } from '@angular/router';
import { isPlatformBrowser } from '@angular/common';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly API_URL = '/api/auth';
  private readonly TOKEN_KEY = 'auth_token';
  private emailConfirm: string = '';
  private isBrowser: boolean;

  constructor(private http: HttpClient, 
    private router: Router,
    @Inject(PLATFORM_ID) private platformId: Object

  ) { 
    this.isBrowser = isPlatformBrowser(this.platformId);
  }

 
  register(userInfo: any): Observable<any> {
    console.log('Đang gửi dữ liệu đăng ký đến API:', userInfo);
    return this.http.post(`${this.API_URL}/register`, userInfo);
  }

  login(credentials: any): Observable<any> {
    console.log('Đang gửi dữ liệu đăng nhập đến API:', credentials);
    return this.http.post(`${this.API_URL}/login`, credentials);
  }

  confirmEmail(email: string, code: string): Observable<any> {
    return this.http.post(`${this.API_URL}/verify-otp`, { email, code });
  }

  setEmailConfirm(email: string): void {
    this.emailConfirm=email;
  }

  get emailConfirmValue(): string {
    return this.emailConfirm;
  }

  saveToken(token: string): void {
    if (this.isBrowser) { // CHỈ LƯU KHI Ở BROWSER
      localStorage.setItem(this.TOKEN_KEY, token);
    }
  }

  getToken(): string | null {
    if (this.isBrowser) { // CHỈ TRUY CẬP KHI Ở BROWSER
      return localStorage.getItem(this.TOKEN_KEY);
    }
    return null; // Trả về null nếu đang ở SSR
  }

  logout(): void {
    if (this.isBrowser) { // CHỈ XÓA KHI Ở BROWSER
      localStorage.removeItem(this.TOKEN_KEY);
    }
    this.router.navigate(['/login']); 
  }

  isLoggedIn(): boolean {
    // Logic này vẫn hoạt động tốt vì nó gọi this.getToken() đã được bảo vệ
    return !!this.getToken();
  }
}
