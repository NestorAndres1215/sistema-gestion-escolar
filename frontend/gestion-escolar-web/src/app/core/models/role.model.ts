import { StatusEnum } from "../constants/status.enum";

export interface RoleRequest {
  name: string;
  description: string;
}

export interface RoleResponse {
  id: number;
  nombre: string;
  descripcion: string;
  status: StatusEnum;
  permisos: string[];
}