import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ProductService } from '../../services/product.service';
import { Product, StockStats } from '../../models/product.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-stock',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './stock.component.html',
  styleUrls: ['./stock.component.css']
})
export class StockComponent implements OnInit {
  currentUser: User | null = null;
  stats: StockStats | null = null;
  availableProducts: Product[] = [];
  lowStockProducts: Product[] = [];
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
      error: (error) => console.error('Erreur stats', error)
    });

    this.productService.getAllProducts().subscribe({
      next: (products) => {
        this.availableProducts = products.filter(p => p.quantite && p.quantite > 10);
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur produits', error);
        this.loading = false;
      }
    });

    this.productService.getLowStockProducts().subscribe({
      next: (products) => {
        this.lowStockProducts = products;
      },
      error: (error) => console.error('Erreur low stock', error)
    });
  }

  logout(): void {
    this.authService.logout();
  }
}

