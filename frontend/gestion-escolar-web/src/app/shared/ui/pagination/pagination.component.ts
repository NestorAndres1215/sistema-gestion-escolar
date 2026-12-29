import { Component, computed, effect, input, output, signal } from '@angular/core';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatSelectModule } from '@angular/material/select';

@Component({
  standalone: true,
  imports: [
    MatSelectModule, 
    MatFormFieldModule
  ],
  selector: 'app-pagination',
  styleUrl: './pagination.component.css',
  templateUrl: './pagination.component.html',
})
export class PaginationComponent  {
  readonly totalItems = input.required<number>();
  readonly currentPage = input<number>(1);
  readonly pageSize = input<number>(10);
  readonly pageChange = output<number>();
  readonly pageSizeChange = output<number>();
  readonly pageSizeOptions = [5, 10, 20, 50];
  readonly selectedSize = signal<number>(10);

  readonly totalPages = computed(() => {
    const size = this.pageSize();
    if (size <= 0) return 1;
    return Math.max(1, Math.ceil(this.totalItems() / size));
  });

  constructor() {
    effect(() => {
      this.selectedSize.set(this.pageSize());
    });
  }

  prev(): void {
    const page = this.currentPage();
    if (page > 1) {
      this.pageChange.emit(page - 1);
    }
  }

  next(): void {
    const page = this.currentPage();
    if (page < this.totalPages()) {
      this.pageChange.emit(page + 1);
    }
  }

  onPageSizeSelect(value: number): void {
    this.selectedSize.set(value);
    this.pageSizeChange.emit(value);
  }

  compareSize = (a: number, b: number): boolean => Number(a) === Number(b);
}
