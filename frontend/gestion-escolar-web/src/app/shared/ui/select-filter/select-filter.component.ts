import { Component, input, output } from '@angular/core';
import { SelectFilterOption } from './models/select-filter-option';

@Component({
  imports: [],
  selector: 'app-select-filter',
  styleUrl: './select-filter.component.css',
  templateUrl: './select-filter.component.html',
})
export class SelectFilterComponent  {
  readonly placeholder = input<string>('Seleccionar');
  readonly options = input.required<SelectFilterOption[]>();
  readonly value = input<string>('');
  readonly valueChange = output<string>();

  onSelect(value: string): void {
    this.valueChange.emit(value);
  }

  compareValue = (a: string, b: string): boolean => a === b;
}
