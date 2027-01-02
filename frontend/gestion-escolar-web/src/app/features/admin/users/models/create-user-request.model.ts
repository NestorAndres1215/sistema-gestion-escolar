import { FormControl } from "@angular/forms";

export interface CreateUserRequest {
  email: string;
  username: string;
  password: string;
  role: string;
}


export interface UserCreateForm {
  email: FormControl<string>;
  username: FormControl<string>;
  password: FormControl<string>;
  confirmPassword: FormControl<string>;
}