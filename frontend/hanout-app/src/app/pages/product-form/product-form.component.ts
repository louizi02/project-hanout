import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ProductService } from '../../services/product.service';
import { ProductRequest, Product } from '../../models/product.model';
import { User } from '../../models/auth.model';

@Component({
  selector: 'app-product-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './product-form.component.html',
  styleUrls: ['./product-form.component.css']
})
export class ProductFormComponent implements OnInit {
  currentUser: User | null = null;
  productData: ProductRequest = {
    nom: '',
    prix: 0,
    quantite: 0
  };
  
  isEditMode = false;
  productId?: number;
  loading = false;
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private productService: ProductService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEditMode = true;
      this.productId = +id;
      this.loadProduct();
    }
  }

  loadProduct(): void {
    if (!this.productId) return;

    this.productService.getProductById(this.productId).subscribe({
      next: (product) => {
        this.productData = {
          nom: product.nom,
          prix: product.prix,
          quantite: product.quantite
        };
      },
      error: (error) => {
        console.error('Erreur lors du chargement du produit', error);
        this.errorMessage = 'Produit introuvable';
      }
    });
  }

  onSubmit(): void {
    if (!this.productData.nom || this.productData.prix < 0 || this.productData.quantite < 0) {
      this.errorMessage = 'Veuillez remplir correctement tous les champs';
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    if (this.isEditMode && this.productId) {
      this.productService.updateProduct(this.productId, this.productData).subscribe({
        next: () => {
          this.router.navigate(['/products']);
        },
        error: (error) => {
          this.loading = false;
          this.errorMessage = error.error?.message || 'Erreur lors de la modification';
        }
      });
    } else {
      this.productService.createProduct(this.productData).subscribe({
        next: () => {
          this.router.navigate(['/products']);
        },
        error: (error) => {
          this.loading = false;
          this.errorMessage = error.error?.message || 'Erreur lors de l\'ajout';
        }
      });
    }
  }

  logout(): void {
    this.authService.logout();
  }
}

