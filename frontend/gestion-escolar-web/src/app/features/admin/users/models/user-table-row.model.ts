import { UserResponse } from "./user-response.model";

export interface UserTableRow extends Omit<UserResponse, 'roles'> {
  roles: string;
}