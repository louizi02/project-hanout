import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ProductService } from '../../services/product.service';
import { Product, StockStats } from '../../models/product.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  currentUser: User | null = null;
  stats: StockStats | null = null;
  recentProducts: Product[] = [];
  loading = true;

  constructor(
    private authService: AuthService,
    private productService: ProductService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.loadData();
  }

  loadData(): void {
    this.productService.getStockStats().subscribe({
      next: (stats) => {
        this.stats = stats;
      },
      error: (error) => console.error('Erreur lors du chargement des stats', error)
    });

    this.productService.getAllProducts().subscribe({
      next: (products) => {
        this.recentProducts = products.slice(0, 5);
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur lors du chargement des produits', error);
        this.loading = false;
      }
    });
  }

  logout(): void {
    this.authService.logout();
  }
}

