export interface Product {
  id?: number;
  nom: string;
  prix: number;
  quantite: number;
  hanoutId?: number;
  dateAjout?: string;
  dateModification?: string;
  statut?: 'Disponible' | 'Stock faible' | 'Rupture';
}

export interface ProductRequest {
  nom: string;
  prix: number;
  quantite: number;
}

export interface StockStats {
  total: number;
  disponible: number;
  stockFaible: number;
  rupture: number;
}

