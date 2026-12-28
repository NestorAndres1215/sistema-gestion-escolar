import { MenuResponse } from './menu-response.model';

export type MenuItem = MenuResponse & {
  mostrarSubMenu: boolean;
  children: MenuItem[];
};
