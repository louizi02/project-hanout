import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { SalesService } from '../../services/sales.service';
import { Sale, SalesStats } from '../../models/sale.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-sales',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './sales.component.html',
  styleUrls: ['./sales.component.css']
})
export class SalesComponent implements OnInit {
  currentUser: User | null = null;
  sales: Sale[] = [];
  stats: SalesStats | null = null;
  loading = true;

  constructor(
    private authService: AuthService,
    private salesService: SalesService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.loadData();
  }

  loadData(): void {
    this.salesService.getSalesStats().subscribe({
      next: (stats) => {
        this.stats = stats;
      },
      error: (error) => console.error('Erreur lors du chargement des stats', error)
    });

    this.salesService.getAllSales().subscribe({
      next: (sales) => {
        this.sales = sales;
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur lors du chargement des ventes', error);
        this.loading = false;
      }
    });
  }

  logout(): void {
    this.authService.logout();
  }
}

