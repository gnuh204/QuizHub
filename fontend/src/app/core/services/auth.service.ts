import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly API_URL = '/api/auth';
  private readonly TOKEN_KEY = 'auth_token';

  constructor(private http: HttpClient) { }

  /**
   * Gửi yêu cầu đăng ký đến backend.
   * Xóa bỏ { responseType: 'text' } để HttpClient tự động xử lý JSON.
   */
  register(userInfo: any): Observable<any> {
    console.log('Đang gửi dữ liệu đăng ký đến API:', userInfo);
    return this.http.post(`${this.API_URL}/register`, userInfo);
  }

  /**
   * Gửi yêu cầu đăng nhập đến backend.
   */
  login(credentials: any): Observable<any> {
    console.log('Đang gửi dữ liệu đăng nhập đến API:', credentials);
    return this.http.post(`${this.API_URL}/login`, credentials);
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem(this.TOKEN_KEY);
  }

  saveToken(token: string): void {
    localStorage.setItem(this.TOKEN_KEY, token);
  }
}