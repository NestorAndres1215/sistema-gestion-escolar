
import { Component, DestroyRef, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import {
  Subject,
  catchError,
  debounceTime,
  distinctUntilChanged,
  map,
  of,
  switchMap,
  finalize,
} from 'rxjs';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';

import { SearchResultItem } from '../../../../../shared/ui/select-filter/models/search-result-model';
import { UserService } from '../../services/user.service';
import { PageHeaderComponent } from '../../../../../shared/ui/page-header/page-header.component';
import { SearchComponent } from '../../../../../shared/ui/search/search.component';
import { SearchResultComponent } from '../../../../../shared/ui/search-result/search-result.component';
import { SearchResultAction } from '../../../../../shared/ui/search-result/types/search-result.types';
import { MatIconModule } from '@angular/material/icon';
import { ButtonComponent } from '../../../../../shared/ui/button/button.component';

@Component({
  imports: [PageHeaderComponent, SearchComponent, SearchResultComponent, MatIconModule, ButtonComponent],
  selector: 'app-user-advanced-search',
  styleUrl: './user-advanced-search.component.css',
  templateUrl: './user-advanced-search.component.html',
})
export class UserAdvancedSearchComponent {
  private readonly userService = inject(UserService);
  private readonly router = inject(Router);
  private readonly destroyRef = inject(DestroyRef);

  private readonly searchSubject = new Subject<string>();

  readonly results = signal<SearchResultItem[]>([]);
  readonly currentQuery = signal('');
  readonly loading = signal(true);

  readonly icon = 'person_search';
  readonly title = 'Búsqueda avanzada de usuarios';
  readonly subtitle = 'Encuentra usuarios utilizando múltiples criterios de búsqueda.';

  readonly sessionAction: SearchResultAction[] = ['message', 'viewProfile'];

  constructor() {
    this.searchSubject
      .pipe(
        debounceTime(300),
        distinctUntilChanged(),

        switchMap((query) => {
          this.loading.set(true);

          const request = query
            ? this.userService.search(query)
            : this.userService.getSearchHistory();

          return request.pipe(
            map((users) =>
              users.map((user) => ({
                id: String(user.id),
                name: user.username,
                title: user.username,
                subtitle: user.email,
                description: user.status === 'ACTIVE' ? 'Activo' : 'Inactivo',
              })),
            ),

            catchError((error) => {
              console.error('Error al buscar usuarios:', error);
              return of([] as SearchResultItem[]);
            }),

            finalize(() => {
              this.loading.set(false);
            }),
          );
        }),

        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe((items) => {
        this.results.set(items);
      });

    // Cargar historial al ingresar.
    this.searchSubject.next('');
  }

  onSearchChange(term: string): void {
    const query = term.trim();

    this.currentQuery.set(query);
    this.searchSubject.next(query);
  }

  onMessage(item: SearchResultItem): void {
    this.router.navigate(['/mensajes', item.id]);
  }

  onViewProfile(item: SearchResultItem): void {
    const id = Number(item.id);

    this.userService.addToSearchHistory(id).subscribe({
      next: () => {
        this.router.navigate(['/admin/usuarios', id]);
      },
      error: (error) => {
        console.error('Error al registrar usuario en el historial:', error);

        // Permitir entrar al perfil aunque falle el historial.
        this.router.navigate(['/admin/usuarios', id]);
      },
    });
  }

  removeFromHistory(item: SearchResultItem): void {
  const userId = Number(item.id);

  this.userService.removeFromSearchHistory(userId).subscribe({
    next: () => {
      this.results.update(items =>
        items.filter(result => result.id !== item.id)
      );
    },
    error: error => {
      console.error('Error al eliminar del historial:', error);
    },
  });
}

clearSearchHistory(): void {
  this.userService.clearSearchHistory().subscribe({
    next: () => {
      this.results.set([]);
    },
    error: (error) => {
      console.error('Error al limpiar el historial:', error);
    },
  });
}
}
