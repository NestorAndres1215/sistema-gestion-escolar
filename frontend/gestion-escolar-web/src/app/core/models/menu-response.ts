export interface MenuResponse {
  id: number;
  code: string;
  name: string;
  icon: string;
  route: string;
  menuOrder: number;
  category: string;
  parent: MenuResponse | null;
  children: MenuResponse[];
  roles: RoleMenuResponse[];
}

export interface RoleMenuResponse {
  id: number;
  name: string;
}
