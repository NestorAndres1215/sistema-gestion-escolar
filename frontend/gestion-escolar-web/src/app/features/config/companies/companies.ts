import { Component, OnInit, OnDestroy, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatTooltipModule } from '@angular/material/tooltip';

import { FormValidationService } from '../../../core/services/form-validation.service';
import { AlertService } from '../../../core/services/alert.service';
import { Button } from '../../../shared/ui/button/button';
import { AuthService } from '../../../core/auth/service/auth.service';
import { PageHeader } from '../../../shared/ui/page-header/page-header';
import { FileService } from '../../../core/services/file.service';
import { HttpErrorService } from '../../../core/services/http-error.service';
import { CompanyService } from '../../../core/modules/companies/services/company.service';
import { CompanyResponse } from '../../../core/modules/companies/models/company-response.model';
import { CompanyRequest } from '../../../core/modules/companies/models/company-request.model';

@Component({
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatIconModule,
    MatButtonModule,
    MatInputModule,
    MatTooltipModule,
    Button,
    PageHeader,
  ],
  selector: 'app-companies',
  styleUrl: './companies.css',
  templateUrl: './companies.html',
})
export class Companies implements OnInit, OnDestroy {
  private readonly fb = inject(FormBuilder);
  private readonly companyService = inject(CompanyService);
  private readonly authService = inject(AuthService);
  private readonly formValidationService = inject(FormValidationService);
  private readonly alertService = inject(AlertService);
  private readonly fileService = inject(FileService);
  private readonly httpErrorService = inject(HttpErrorService);

  readonly editMode = signal(false);
  readonly success = signal(false);
  readonly logoPreview = signal<string | null>(null);
  readonly company = signal<CompanyResponse | null>(null);

  readonly icon = 'business';
  readonly title = 'Mi compañía';
  readonly subtitle = 'Administra la información de tu institución';

  selectedFile: File | null = null;

  readonly companyForm = this.fb.group({
    name: ['', Validators.required],
    businessName: ['', Validators.required],
    taxId: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    phone: ['', Validators.required],
    address: ['', Validators.required],
    city: ['', Validators.required],
    country: ['', Validators.required],
    website: [''],
  });

  readonly inicial = computed(() => this.company()?.name?.charAt(0).toUpperCase() ?? '');

  async ngOnInit(): Promise<void> {
    await this.getCompany();
  }

  ngOnDestroy(): void {
    this.releaseLogoPreview();
  }

  async getCompany(): Promise<void> {
    const data = await firstValueFrom(this.companyService.findByCode('COMSANANDRES'));

    this.company.set(data);

    await this.loadLogoPreview(data.logoUrl);

    this.patchForm(data);
  }

  private async loadLogoPreview(logoUrl: string): Promise<void> {
    if (!logoUrl) {
      this.releaseLogoPreview();
      this.logoPreview.set(null);
      return;
    }

    const blob = await firstValueFrom(this.fileService.preview(logoUrl, ''));

    this.releaseLogoPreview();

    this.logoPreview.set(URL.createObjectURL(blob));
  }

  private releaseLogoPreview(): void {
    const previousUrl = this.logoPreview();

    if (previousUrl?.startsWith('blob:')) {
      URL.revokeObjectURL(previousUrl);
    }
  }

  private patchForm(companyResponse: CompanyResponse): void {
    this.companyForm.patchValue(companyResponse);
  }

  async toggleEdit(): Promise<void> {
    const company = this.company();

    if (!company) {
      return;
    }

    this.selectedFile = null;

    await this.loadLogoPreview(company.logoUrl);

    this.patchForm(company);
    this.editMode.set(true);
  }

  async cancelar(): Promise<void> {
    const company = this.company();

    if (!company) {
      return;
    }

    this.selectedFile = null;

    await this.loadLogoPreview(company.logoUrl);

    this.patchForm(company);
    this.editMode.set(false);
  }

  async guardar(): Promise<void> {
    if (!this.formValidationService.validate(this.companyForm)) {
      return;
    }

    const company = this.company();

    if (!company) {
      return;
    }

    const formValue = this.companyForm.getRawValue();

    const request: CompanyRequest = {
      code: company.code,
      name: formValue.name ?? '',
      businessName: formValue.businessName ?? '',
      taxId: formValue.taxId ?? '',
      email: formValue.email ?? '',
      phone: formValue.phone ?? '',
      address: formValue.address ?? '',
      city: formValue.city ?? '',
      country: formValue.country ?? '',
      website: formValue.website ?? '',
    };

    try {
      await firstValueFrom(
        this.companyService.update(company.id, this.selectedFile ?? undefined, request),
      );

      this.editMode.set(false);
      this.success.set(true);
      this.selectedFile = null;

      await this.getCompany();
    } catch (error: unknown) {
      this.alertService.error(this.httpErrorService.getMessage(error));
    }
  }

  onLogoChange(event: Event): void {
    const input = event.target as HTMLInputElement;

    if (!input.files?.length) {
      return;
    }

    this.selectedFile = input.files[0];

    const reader = new FileReader();

    reader.onload = () => {
      this.releaseLogoPreview();
      this.logoPreview.set(reader.result as string);
    };

    reader.readAsDataURL(this.selectedFile);
  }

  triggerLogoInput(): void {
    document.getElementById('logo-input')?.click();
  }
}
