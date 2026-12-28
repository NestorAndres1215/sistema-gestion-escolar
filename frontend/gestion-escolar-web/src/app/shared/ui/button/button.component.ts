import { Component, input, output } from '@angular/core';
import { ButtonShape, ButtonVariant } from './types/button.types';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTooltipModule } from '@angular/material/tooltip';

@Component({
  imports: [MatButtonModule, MatIconModule, MatTooltipModule],
  selector: 'app-button',
  styleUrl: './button.component.css',
  templateUrl: './button.component.html',
})
export class ButtonComponent {
  readonly label = input<string>('');
  readonly icon = input<string>('');
  readonly iconPosition = input<'left' | 'right'>('left');
  readonly variant = input<ButtonVariant>('primary');
  readonly shape = input<ButtonShape>('default');
  readonly tooltip = input<string>('');
  readonly disabled = input<boolean>(false);
  readonly clicked = output<void>();

  onClick(): void {
    this.clicked.emit();
  }
}
