import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AccountInfo } from '../account-info/account-info';
import { TransactionInfo } from '../transaction-info/transaction-info';
import { Transactions } from '../transactions/transactions';
import { AccountService } from '../../services/account';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, AccountInfo, TransactionInfo, Transactions],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css']
})
export class Dashboard implements OnInit {
  accountNumber!: number;
  refreshToken = 0;
  closeError = '';
  showConfirm = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private accountService: AccountService
  ) {}

  ngOnInit(): void {
    const param = this.route.snapshot.queryParamMap.get('accountNumber');
    if (!param) {
      this.router.navigate(['/login']);
      return;
    }
    this.accountNumber = Number(param);
  }

  onTransactionComplete() {
    this.refreshToken++;
  }

  signOut() {
    this.router.navigate(['/login']);
  }

  confirmClose() {
    this.showConfirm = true;
  }

  cancelClose() {
    this.showConfirm = false;
  }

  closeAccount() {
    this.accountService.closeAccount(this.accountNumber).subscribe({
      next: (refund) => {
        this.router.navigate(['/login']);
      },
      error: (err) => {
        this.closeError = err.error || 'Failed to close account.';
        this.showConfirm = false;
      }
    });
  }
}

