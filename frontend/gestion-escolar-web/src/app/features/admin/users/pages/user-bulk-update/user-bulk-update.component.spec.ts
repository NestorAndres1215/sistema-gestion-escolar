import { ComponentFixture, TestBed } from '@angular/core/testing';
import { UserBulkUpdateComponent } from './user-bulk-update.component';

describe('UserBulkUpdateComponent', () => {
  let component: UserBulkUpdateComponent;
  let fixture: ComponentFixture<UserBulkUpdateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UserBulkUpdateComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(UserBulkUpdateComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
