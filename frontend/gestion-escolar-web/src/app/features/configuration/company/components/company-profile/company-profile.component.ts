
import { Component, input, output } from '@angular/core';
import { CompanyResponse } from '../../models/company-response.model';

import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

import { ButtonComponent } from '../../../../../shared/ui/button/button.component';




@Component({
  selector: 'app-company-profile',
  standalone: true,
  imports: [
    MatIconModule,
    MatButtonModule,
    MatTooltipModule,
    ButtonComponent
  ],
  templateUrl: './company-profile.component.html',
  styleUrl: './company-profile.component.css'
})
export class CompanyProfileComponent {

  readonly company = input.required<CompanyResponse | null>();
  readonly logoPreview = input<string | null>(null);
  readonly inicial = input('');
  readonly editMode = input(false);

  readonly edit = output<void>();
  readonly cancel = output<void>();
  readonly save = output<void>();
  readonly logoChange = output<Event>();
}
