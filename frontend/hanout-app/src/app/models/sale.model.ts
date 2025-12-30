export interface Sale {
  id?: number;
  productId: number;
  productName: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  hanoutId?: number;
  saleDate?: string;
  notes?: string;
}

export interface SaleRequest {
  productId: number;
  quantity: number;
  notes?: string;
}

export interface SalesStats {
  totalSales: number;
  totalRevenue: number;
  todayRevenue: number;
  weekRevenue: number;
  monthRevenue: number;
  averageSaleAmount: number;
}

