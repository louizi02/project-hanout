import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { SalesService } from '../../services/sales.service';
import { ProductService } from '../../services/product.service';
import { SaleRequest } from '../../models/sale.model';
import { Product } from '../../models/product.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-sale-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './sale-form.component.html',
  styleUrls: ['./sale-form.component.css']
})
export class SaleFormComponent implements OnInit {
  currentUser: User | null = null;
  saleData: SaleRequest = {
    productId: 0,
    quantity: 1,
    notes: ''
  };

  products: Product[] = [];
  selectedProduct: Product | null = null;
  totalPrice: number = 0;
  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private authService: AuthService,
    private salesService: SalesService,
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
        this.products = products.filter(p => p.quantite && p.quantite > 0);
      },
      error: (error) => {
        console.error('Erreur lors du chargement des produits', error);
        this.errorMessage = 'Impossible de charger les produits';
      }
    });
  }

  onProductChange(): void {
    const productId = Number(this.saleData.productId);
    this.selectedProduct = this.products.find(p => p.id === productId) || null;
    this.calculateTotal();
    this.errorMessage = '';
  }

  calculateTotal(): void {
    if (this.selectedProduct && this.saleData.quantity > 0) {
      this.totalPrice = this.selectedProduct.prix * this.saleData.quantity;
    } else {
      this.totalPrice = 0;
    }
  }

  onSubmit(): void {
    if (!this.saleData.productId || !this.saleData.quantity) {
      this.errorMessage = 'Veuillez sélectionner un produit et une quantité';
      return;
    }

    if (this.selectedProduct && this.saleData.quantity > this.selectedProduct.quantite) {
      this.errorMessage = 'Stock insuffisant';
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';

    this.salesService.createSale(this.saleData).subscribe({
      next: (sale) => {
        this.successMessage = `Vente enregistrée avec succès ! Total : ${sale.totalPrice} DH`;
        
        setTimeout(() => {
          this.router.navigate(['/sales']);
        }, 2000);
      },
      error: (error) => {
        this.loading = false;
        this.errorMessage = error.error?.message || 'Erreur lors de l\'enregistrement de la vente';
      }
    });
  }

  logout(): void {
    this.authService.logout();
  }
}

