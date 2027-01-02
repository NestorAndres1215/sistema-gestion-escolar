import { Component, inject, OnInit, signal } from '@angular/core';
import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';

import { TableAction } from '../../../../../shared/ui/data-table/types/data-table.types';
import { firstValueFrom } from 'rxjs';
import { Router } from '@angular/router';
import { TableColumn } from '../../../../../shared/ui/data-table/models/table.model';
import { UserService } from '../../services/user.service';
import { PaginationComponent } from '../../../../../shared/ui/pagination/pagination.component';
import { DataTableComponent } from '../../../../../shared/ui/data-table/data-table.component';
import { SearchComponent } from '../../../../../shared/ui/search/search.component';
import { UserTableRow } from '../../models/user-table-row.model';

@Component({
  imports: [DataTableComponent, PaginationComponent, PageHeaderComponent, SearchComponent],
  selector: 'app-user-list',
  styleUrl: './user-list.component.css',
  templateUrl: './user-list.component.html',
})
export class UserListComponent implements OnInit {
  private readonly userService = inject(UserService);
  private readonly router = inject(Router);
  readonly users = signal<UserTableRow[]>([]);
  readonly totalItems = signal(0);
  readonly currentPage = signal(1);
  readonly pageSize = signal(5);
  readonly searchTerm = signal('');
  readonly statusFilter = signal('ACTIVE');
  readonly icon = 'manage_accounts';
  readonly title = 'Gestión de usuarios';
  readonly subtitle = 'Búsqueda, filtros y administración de usuarios del sistema';

  readonly columns: TableColumn[] = [
    { key: 'username', label: 'Usuario', sortable: true },
    { key: 'email', label: 'Correo', sortable: true },
    { key: 'roles', label: 'Rol', sortable: true },
    { key: 'status', label: 'Estado', width: '120px' },
  ];

  async ngOnInit(): Promise<void> {
    this.loadUsers();
  }

  async loadUsers(): Promise<void> {
    const response = await firstValueFrom(
      this.userService.getByStatus(
        this.statusFilter(),
        this.currentPage() - 1,
        this.pageSize(),
        this.searchTerm(),
      ),
    );
    this.users.set(
      response.content.map((user) => ({
        ...user,
        roles: Array.from(user.roles).join(', '),
      })),
    );

    this.totalItems.set(response.totalElements);
  }
  onSearch(term: string): void {
    this.searchTerm.set(term);
    this.currentPage.set(1);
    this.loadUsers();
  }

  onStatusFilterChange(status: string): void {
    this.statusFilter.set(status);
    this.currentPage.set(1);
    this.loadUsers();
  }

  onPageChange(page: number): void {
    this.currentPage.set(page);
    this.loadUsers();
  }

  onPageSizeChange(size: number): void {
    this.pageSize.set(size);
    this.currentPage.set(1);
    this.loadUsers();
  }

  readonly tableActions: TableAction[] = ['detail', 'edit'];

  onDetail(userResponse: UserTableRow): void {
    this.router.navigate(['/admin/usuarios', userResponse.id]);
  }

  onEdit(userResponse: UserTableRow): void {
    this.router.navigate(['/admin/usuarios', userResponse.id, 'edit']);
  }
}
