import { Component, inject, input } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
import { Router } from '@angular/router';
import { MatSidenav } from '@angular/material/sidenav';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [CommonModule, MatIconModule, MatListModule],
  templateUrl: './sidebar.html',
  styleUrl: './sidebar.css',
})
export class Sidebar {
  readonly mainMenus = input<any[]>([]);
  readonly footerText = input('');
  readonly isMobile = input(false);
  readonly sidenavRef = input<MatSidenav | null>(null);

  private readonly router = inject(Router);

  toggleSubMenu(menuResponse: any): void {
    menuResponse.mostrarSubMenu = !menuResponse.mostrarSubMenu;
  }

  handleClick(menuResponse: any): void {
    if (menuResponse.children?.length) {
      this.toggleSubMenu(menuResponse);
      return;
    }

    if (menuResponse.route) {
      this.router.navigateByUrl(menuResponse.route);

      if (this.isMobile()) {
        this.sidenavRef()?.close();
      }
    }
  }

  hasChildren(menuResponse: any): boolean {
    return !!menuResponse.children?.length;
  }
}
