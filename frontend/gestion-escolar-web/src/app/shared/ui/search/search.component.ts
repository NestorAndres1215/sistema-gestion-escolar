import { Component, input, output, signal } from '@angular/core';
import { toObservable } from '@angular/core/rxjs-interop';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { debounceTime, distinctUntilChanged } from 'rxjs';

@Component({
  standalone: true,
  imports: [
    FormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatButtonModule
  ],
  selector: 'app-search',
  styleUrl: './search.component.css',
  templateUrl: './search.component.html',
})
export class SearchComponent {
  readonly placeholder = input<string>('Buscar...');
  readonly debounceMs = input<number>(300);
  readonly searchChange = output<string>();
  readonly value = signal<string>('');

  constructor() {
    const value$ = toObservable(this.value);

    value$.pipe(debounceTime(this.debounceMs()), distinctUntilChanged()).subscribe((term) => {
      this.searchChange.emit(term.trim());
    });
  }

  onInputChange(term: string): void {
    this.value.set(term);
  }

  clear(): void {
    this.value.set('');
    this.searchChange.emit('');
  }
}
