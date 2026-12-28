import { BreakpointObserver } from '@angular/cdk/layout';
import { ChangeDetectorRef, Component, computed, inject, OnDestroy, OnInit, signal, ViewChild } from '@angular/core';
import { MatSidenav, MatSidenavModule } from '@angular/material/sidenav';
import { Subscription, firstValueFrom } from 'rxjs';
import { AuthService } from '../../../features/auth/services/auth.service';
import { CompanyService } from '../../../features/configuration/company/services/company.service';
import { ROLES } from '../../constants/roles';
import { MenuItem } from '../models/menu-item.model';
import { MenuResponse } from '../models/menu-response.model';
import { MenuService } from '../services/menu.service';
import { RouterModule } from '@angular/router';
import { AdminToolbarComponent } from './components/admin-toolbar/admin-toolbar.component';
import { AdminSidebarComponent } from './components/admin-sidebar/admin-sidebar.component';

@Component({
  imports: [MatSidenavModule, RouterModule, AdminToolbarComponent, AdminSidebarComponent],
  selector: 'app-admin-layout',
  styleUrl: './admin-layout.component.css',
  templateUrl: './admin-layout.component.html',
})
export class AdminLayoutComponent implements OnInit, OnDestroy {
  @ViewChild('sidenav')
  sidenav!: MatSidenav;

  readonly isMobile = signal(false);
  readonly user = signal<any | null>(null);
  readonly userRoleName = signal('');
  readonly username = signal('');
  readonly codigo = signal(0);
  readonly mainMenus = signal<MenuItem[]>([]);
  readonly footerText = signal('Sistema seguro · v1.0.0');
  readonly nameSchool = signal('');
  private readonly menuService = inject(MenuService);
  private readonly bp = inject(BreakpointObserver);
  private readonly authService = inject(AuthService);
  private readonly cdr = inject(ChangeDetectorRef);
  private readonly companyService = inject(CompanyService);
  private interval!: ReturnType<typeof setInterval>;
  private bpSub?: Subscription;

  async ngOnInit(): Promise<void> {
    await this.getCompanies();
    await this.getUsername();
    await this.loadMenus();
    this.initBreakpointObserver();
  }

  private initBreakpointObserver(): void {
    this.bpSub = this.bp.observe(['(max-width: 768px)']).subscribe((result) => {
      const isMobile = result.matches;

      this.isMobile.set(isMobile);

      if (isMobile && this.sidenav?.opened) {
        this.sidenav.close();
      }
    });
  }

  ngOnDestroy(): void {
    clearInterval(this.interval);
    this.bpSub?.unsubscribe();
  }

  async getUsername(): Promise<void> {
    try {
      const user = await firstValueFrom(this.authService.getCurrentUser());

      if (!user) {
        this.username.set('');
        this.userRoleName.set('');
        return;
      }

      this.user.set(user);
      this.username.set(user.username);
      this.userRoleName.set([...user.roles][0]);
    } catch (error) {
      console.error('Error al obtener el usuario actual:', error);
    }
  }

  async loadMenus(): Promise<void> {
    try {
      const role = this.userRoleName();

      if (!role) {
        this.mainMenus.set([]);
        return;
      }

      const menus = await firstValueFrom(this.menuService.findAllWithChildren([role]));

      const userMenus = menus
        .filter((menu): menu is MenuResponse => menu !== null)
        .sort(this.byOrder)
        .map((menu) => this.buildMenuTree(menu));

      this.mainMenus.set(userMenus);
      this.cdr.markForCheck();
    } catch (error) {
      console.error('Error al cargar los menús:', error);
    }
  }

  private byOrder = (a: MenuResponse, b: MenuResponse): number =>
    Number(a.menuOrder) - Number(b.menuOrder);

  private buildMenuTree(menu: MenuResponse): MenuItem {
    return {
      ...menu,
      children: (menu.children ?? []).sort(this.byOrder).map((child) => this.buildMenuTree(child)),
      mostrarSubMenu: false,
    };
  }

  async getCompanies(): Promise<void> {
    const company = await firstValueFrom(this.companyService.findByCode('CSM001'));
    this.nameSchool.set(company.name);
  }

  isAdmin = computed(() => this.userRoleName() === ROLES.ROLE_ADMIN);
}

