import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { AccountService, NewAccountRequest } from '../../services/account';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-create-account',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './new-account.html',
  styleUrls: ['./new-account.css']
})
export class NewAccount implements OnInit {
  accountForm!: FormGroup;
  errorMessage = '';
  successMessage = '';
  userName = '';

  constructor(
    private fb: FormBuilder,
    private accountService: AccountService,
    private router: Router
  ) {}

  ngOnInit(): void {
    // Get username from router state (from SignUp)
    const stateUserName = history.state.userName;
    if (!stateUserName) {
      this.errorMessage = "Username missing! Please sign up first.";
      return; // stop form if username missing
    }
    this.userName = stateUserName;

    this.accountForm = this.fb.group({
      accountName: ['', Validators.required],
      type: ['', Validators.required], // must match backend enum exactly
      balance: [0, [Validators.required, Validators.min(0)]],
      userName: [this.userName, Validators.required] // hidden, prefilled
    });
  }

  onSubmit() {
    if (this.accountForm.invalid) {
      this.errorMessage = "Please fill all fields correctly.";
      return;
    }

    // Convert type to uppercase to match backend enum
    const payload: NewAccountRequest = {
      userName: this.userName,
      accountName: this.accountForm.value.accountName,
      type: this.accountForm.value.type.toUpperCase(), // ensure enum matches
      balance: this.accountForm.value.balance
    };

    this.accountService.createAccount(payload).subscribe({
      next: () => {
        this.successMessage = 'Account created successfully!';
        this.errorMessage = '';
        this.accountForm.reset({ userName: this.userName });
        // Navigate to login page with username prefilled
        this.router.navigate(['/login'], { queryParams: { userName: this.userName } });
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Error creating account';
        this.successMessage = '';
      }
    });
  }
}
