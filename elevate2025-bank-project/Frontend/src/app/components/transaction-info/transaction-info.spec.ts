import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TransactionInfo } from './transaction-info';

describe('TransactionInfo', () => {
  let component: TransactionInfo;
  let fixture: ComponentFixture<TransactionInfo>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TransactionInfo],
    }).compileComponents();

    fixture = TestBed.createComponent(TransactionInfo);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
