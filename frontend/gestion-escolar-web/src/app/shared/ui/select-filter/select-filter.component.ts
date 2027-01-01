import { Component, input, output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';

import { SelectFilterOption } from './models/select-filter-option';
import { MatSelectModule } from '@angular/material/select';

@Component({
  selector: 'app-select-filter',
  standalone: true,
  imports: [MatSelectModule, MatFormFieldModule],
  templateUrl: './select-filter.component.html',
  styleUrl: './select-filter.component.css',
})
export class SelectFilterComponent {
  readonly placeholder = input<string>('Seleccionar');
  readonly options = input.required<SelectFilterOption[]>();
  readonly value = input<string>('');
  readonly valueChange = output<string>();

  onSelect(value: string): void {
    this.valueChange.emit(value);
  }

  compareValue = (a: string, b: string): boolean => a === b;
}