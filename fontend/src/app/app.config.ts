// src/app/app.config.ts
import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withFetch } from '@angular/common/http';
import { provideClientHydration } from '@angular/platform-browser';
import { provideZonelessChangeDetection } from '@angular/core'; // Sử dụng lại provideZonelessChangeDetection

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    // Đưa cấu hình về lại zoneless
    provideZonelessChangeDetection(), 
    
    provideRouter(routes), 
    provideClientHydration(),
    provideHttpClient(withFetch())
  ]
};