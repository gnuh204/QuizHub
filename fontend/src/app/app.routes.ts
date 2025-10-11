import { Routes } from '@angular/router';
import { routes as authRoutes } from './features/Auth/auth.routes';
import { MainLayoutComponent } from './shared/main-layout/main-layout';
import { HomeComponent } from './features/home/home';

export const routes: Routes = [
    // Các route không có layout (đăng nhập, đăng ký) sẽ được xử lý trước
    ...authRoutes,

    // Các route có layout chính (header, sidebar)
    {
        path: '',
        component: MainLayoutComponent,
        // Sau này bạn có thể thêm AuthGuard ở đây để bảo vệ các route này
        // canActivate: [authGuard],
        children: [
            { path: '', redirectTo: 'home', pathMatch: 'full' }, // Chuyển hướng từ trang gốc đến /home
            { path: 'home', component: HomeComponent },
            // ... các trang khác có layout (ví dụ: /products, /profile) sẽ được thêm ở đây
        ]
    },

    // Nếu người dùng gõ sai URL, chuyển hướng họ về trang chủ
    { path: '**', redirectTo: 'home' }
];