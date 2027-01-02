import { FormControl } from "@angular/forms";

export interface UpdateUserRequest {
  email: string;
  username: string;
  role: string;
}

export interface UserEditForm {
  username: FormControl<string>;
  email: FormControl<string>;
}