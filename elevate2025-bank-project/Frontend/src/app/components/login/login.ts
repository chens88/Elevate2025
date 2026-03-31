import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { AccountService, LoginRequest } from '../../services/account';
import { Router, ActivatedRoute, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login implements OnInit {
  loginForm!: FormGroup;
  errorMessage = '';

  constructor(
    private fb: FormBuilder,
    private accountService: AccountService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    const prefilledUserName = this.route.snapshot.queryParamMap.get('userName') || '';
    this.loginForm = this.fb.group({
      userName: [prefilledUserName, Validators.required],
      password: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.loginForm.invalid) return;
    const loginData: LoginRequest = this.loginForm.value;
    this.accountService.login(loginData).subscribe({
      next: (res: any) => {
        console.log('Login response:', res);
        if (!res || !res.accountNumber) {
          this.errorMessage = 'No account number returned from server';
          return;
        }
        this.router.navigate(['/dashboard'], {
          queryParams: { accountNumber: res.accountNumber }
        });
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Invalid username or password';
      }
    });
  }
}