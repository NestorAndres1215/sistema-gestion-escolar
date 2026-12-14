import { MenuResponse } from './menu-response';

export type MenuItem = MenuResponse & {
  mostrarSubMenu: boolean;
  children: MenuItem[];
};
