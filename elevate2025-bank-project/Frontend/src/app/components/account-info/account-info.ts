import { Component, Input } from '@angular/core';
import { AccountService } from '../../services/account';
import { CommonModule } from '@angular/common';
import { Observable, BehaviorSubject, EMPTY, combineLatest } from 'rxjs';
import { switchMap, map, catchError, filter, tap } from 'rxjs/operators';

@Component({
  selector: 'app-account-info',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './account-info.html',
  styleUrls: ['./account-info.css']
})
export class AccountInfo {
  private accountNumber$ = new BehaviorSubject<number | null>(null);
  private refresh$ = new BehaviorSubject<number>(0);

  account$: Observable<any> = combineLatest([
    this.accountNumber$.pipe(filter(v => v != null)),
    this.refresh$
  ]).pipe(
    switchMap(([accountNumber]) =>
      this.accountService.getAccountInfo(accountNumber!).pipe(
        map(res => ({
      accountName: res.accountName,
      id: res.accountNumber,
      routingNumber: res.routingNumber,
      balance: res.balance,
      type: res.type
    })),
        catchError(err => { console.error('Account error:', err); return EMPTY; })
      )
    )
  );

  constructor(private accountService: AccountService) {}

  @Input()
  set accountNumber(value: number) {
    console.log('accountNumber input set to:', value);
    this.accountNumber$.next(value);
  }

  @Input()
  set refreshToken(value: number) {
    this.refresh$.next(value);
  }
}

