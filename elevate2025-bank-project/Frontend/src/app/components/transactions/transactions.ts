import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AccountService } from '../../services/account';

type ActionTab = 'deposit' | 'withdraw' | 'transfer';

@Component({
  selector: 'app-transactions',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './transactions.html',  // ← was transaction-actions.html
  styleUrls: ['./transactions.css']    // ← was transaction-actions.css
})
export class Transactions {
  @Input() accountNumber!: number;
  @Output() transactionComplete = new EventEmitter<void>();

  activeTab: ActionTab = 'deposit';

  depositAmount: number | null = null;
  withdrawAmount: number | null = null;
  fromAccountRoutingCode = '';
  toAccountNumber: number | null = null;
  toAccountRoutingCode = '';
  transferAmount: number | null = null;

  loading = false;
  successMessage = '';
  errorMessage = '';

  constructor(private accountService: AccountService) {}

  setTab(tab: ActionTab) {
    this.activeTab = tab;
    this.clearMessages();
  }

  clearMessages() {
    this.successMessage = '';
    this.errorMessage = '';
  }

  onDeposit() {
    if (!this.depositAmount || this.depositAmount <= 0) {
      this.errorMessage = 'Please enter a valid deposit amount.';
      return;
    }
    this.loading = true;
    this.clearMessages();
    this.accountService.deposit(this.accountNumber, this.depositAmount).subscribe({
      next: res => {
        this.successMessage = `Deposit successful! New balance: $${res.balance?.toFixed(2)}`;
        this.depositAmount = null;
        this.loading = false;
        this.transactionComplete.emit();
      },
      error: err => {
        this.errorMessage = err.error || 'Deposit failed.';
        this.loading = false;
      }
    });
  }

  onWithdraw() {
    if (!this.withdrawAmount || this.withdrawAmount <= 0) {
      this.errorMessage = 'Please enter a valid withdrawal amount.';
      return;
    }
    this.loading = true;
    this.clearMessages();
    this.accountService.withdraw(this.accountNumber, this.withdrawAmount).subscribe({
      next: res => {
        this.successMessage = `Withdrawal successful! New balance: $${res.balance?.toFixed(2)}`;
        this.withdrawAmount = null;
        this.loading = false;
        this.transactionComplete.emit();
      },
      error: err => {
        this.errorMessage = err.error || 'Withdrawal failed.';
        this.loading = false;
      }
    });
  }

  onTransfer() {
    if (
      !this.toAccountNumber ||
      !this.fromAccountRoutingCode ||
      !this.toAccountRoutingCode ||
      !this.transferAmount ||
      this.transferAmount <= 0
    ) {
      this.errorMessage = 'Please fill in all transfer fields.';
      return;
    }
    this.loading = true;
    this.clearMessages();
    this.accountService.transfer(
      this.accountNumber,
      this.fromAccountRoutingCode,
      this.toAccountNumber,
      this.toAccountRoutingCode,
      this.transferAmount
    ).subscribe({
      next: res => {
        this.successMessage = `Transfer successful! New balance: $${res.balance?.toFixed(2)}`;
        this.toAccountNumber = null;
        this.fromAccountRoutingCode = '';
        this.toAccountRoutingCode = '';
        this.transferAmount = null;
        this.loading = false;
        this.transactionComplete.emit();
      },
      error: err => {
        this.errorMessage = err.error || 'Transfer failed.';
        this.loading = false;
      }
    });
  }
}
