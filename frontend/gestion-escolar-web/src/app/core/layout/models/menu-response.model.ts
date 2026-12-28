import { RoleMenuResponse } from './role-menu-response.model';

export interface MenuResponse {
  id: number;
  code: string;
  name: string;
  icon: string;
  route: string | null;
  menuOrder: number;
  category: string;
  parent: MenuResponse | null;
  children: MenuResponse[];
  roles: RoleMenuResponse[];
}