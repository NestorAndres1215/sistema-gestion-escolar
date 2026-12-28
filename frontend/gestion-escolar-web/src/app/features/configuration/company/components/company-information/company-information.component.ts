
import { Component, input } from '@angular/core';
import { ReactiveFormsModule, FormGroup } from '@angular/forms';
import { CompanyResponse } from '../../models/company-response.model';

import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';

@Component({
  selector: 'app-company-information',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    MatIconModule,
    MatInputModule
  ],
  templateUrl: './company-information.component.html',
  styleUrl: './company-information.component.css'
})
export class CompanyInformationComponent {

  readonly company = input.required<CompanyResponse | null>();
  readonly companyForm = input.required<FormGroup>();
  readonly editMode = input(false);
}
