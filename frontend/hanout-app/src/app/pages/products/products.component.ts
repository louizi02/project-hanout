import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ProductService } from '../../services/product.service';
import { Product } from '../../models/product.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit {
  currentUser: User | null = null;
  products: Product[] = [];
  loading = true;

  constructor(
    private authService: AuthService,
    private productService: ProductService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.loadProducts();
  }

  loadProducts(): void {
    this.productService.getAllProducts().subscribe({
      next: (products) => {
        this.products = products;
        this.loading = false;
      },
      error: (error) => {
        console.error('Erreur lors du chargement des produits', error);
        this.loading = false;
      }
    });
  }

  deleteProduct(product: Product): void {
    if (!product.id) return;

    const confirmation = confirm(`Êtes-vous sûr de vouloir supprimer "${product.nom}" ?`);
    if (!confirmation) return;

    this.productService.deleteProduct(product.id).subscribe({
      next: () => {
        this.products = this.products.filter(p => p.id !== product.id);
        alert('Produit supprimé avec succès');
      },
      error: (error) => {
        console.error('Erreur lors de la suppression', error);
        alert('Erreur lors de la suppression du produit');
      }
    });
  }

  logout(): void {
    this.authService.logout();
  }
}

