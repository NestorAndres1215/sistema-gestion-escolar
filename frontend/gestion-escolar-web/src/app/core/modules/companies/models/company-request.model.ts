export interface CompanyRequest {
  code: string;
  name: string;
  businessName: string;
  taxId: string;
  email: string;
  phone: string;
  address: string;
  city: string;
  country: string;
  website?: string | null;
}