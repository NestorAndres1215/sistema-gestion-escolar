export interface UserResponse {
  id: number;
  name: string;
  username: string;
  email: string;
  status: string;
  roles: Set<string>;
  createdAt: string;
  updatedAt: string;
}

