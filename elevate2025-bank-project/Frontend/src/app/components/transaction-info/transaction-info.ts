import { Component, Input } from '@angular/core';
import { AccountService } from '../../services/account';
import { CommonModule } from '@angular/common';
import { Observable, BehaviorSubject, combineLatest, of } from 'rxjs';
import { switchMap, catchError, filter, tap } from 'rxjs/operators';

@Component({
  selector: 'app-transaction-info',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './transaction-info.html',
  styleUrls: ['./transaction-info.css']
})
export class TransactionInfo {
  private accountNumber$ = new BehaviorSubject<number | null>(null);
  private refresh$ = new BehaviorSubject<number>(0);

  transactions$: Observable<any[]> = combineLatest([
    this.accountNumber$.pipe(filter(v => v != null)),
    this.refresh$
  ]).pipe(
    switchMap(([accountNumber]) =>
      this.accountService.getAccountTransactions(accountNumber!).pipe(
        tap(res => console.log('Transactions:', res)),
        catchError(err => { console.error(err); return of([]); })
      )
    )
  );

  constructor(private accountService: AccountService) {}

  @Input()
  set accountNumber(value: number) {
    this.accountNumber$.next(value);
  }

  @Input()
  set refreshToken(value: number) {
    this.refresh$.next(value);
  }
}

