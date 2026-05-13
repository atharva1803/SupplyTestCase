import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class AuthService {

  login(token: string, role: string) {
    localStorage.setItem('token', token);
    localStorage.setItem('role', role);
  }

  logout() {
    localStorage.clear();
  }

  get getLoginStatus() {
    return !!localStorage.getItem('token');
  }

  get getRole() {
    return localStorage.getItem('role');
  }
}