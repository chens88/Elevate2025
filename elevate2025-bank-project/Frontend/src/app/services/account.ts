import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface SignUpRequest {
  userName: string;
  password: string;
  firstName: string;
  lastName: string;
  email: string;
  phoneNumber: string;
}

export interface NewAccountRequest {
  userName: string;
  accountName: string;
  type: string;
  balance: number;
}

export interface LoginRequest {
  userName: string;
  password: string;
}

@Injectable({
  providedIn: 'root'
})
export class AccountService {
  private baseUrl = 'http://localhost:8088/account';

  constructor(private http: HttpClient) {}

  createUser(user: SignUpRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/signup`, user);
  }

  createAccount(account: NewAccountRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/newaccount`, account);
  }

  login(account: LoginRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, account);
  }

  getAccountInfo(accountNumber: number) {
    return this.http.get<any>(`${this.baseUrl}/accountinfo/${accountNumber}`);
  }

  getAccountTransactions(accountNumber: number) {
    return this.http.get<any[]>(`${this.baseUrl}/transactions/${accountNumber}`);
  }

  deposit(accountNumber: number, depositAmount: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/deposit`, {
      accountNumber,
      depositAmount
    });
  }

  withdraw(accountNumber: number, amount: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/withdraw`, {
      accountNumber,
      amount
    });
  }

  transfer(
    fromAccountNumber: number,
    fromAccountRoutingCode: string,
    toAccountNumber: number,
    toAccountRoutingCode: string,
    amount: number
  ): Observable<any> {
    return this.http.post(`${this.baseUrl}/transfer`, {
      fromAccountNumber,
      fromAccountRoutingCode,
      toAccountNumber,
      toAccountRoutingCode,
      amount
    });
  }

  closeAccount(accountNumber: number): Observable<number> {
    return this.http.post<number>(`${this.baseUrl}/closeaccount`, { accountNumber });
  }
}
