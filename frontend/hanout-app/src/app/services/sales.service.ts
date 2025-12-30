import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Sale, SaleRequest, SalesStats } from '../models/sale.model';

@Injectable({
  providedIn: 'root'
})
export class SalesService {
  private apiUrl = 'http://localhost:8080/api/sales';

  constructor(private http: HttpClient) {}

  getAllSales(): Observable<Sale[]> {
    return this.http.get<Sale[]>(this.apiUrl);
  }

  getSaleById(id: number): Observable<Sale> {
    return this.http.get<Sale>(`${this.apiUrl}/${id}`);
  }

  createSale(sale: SaleRequest): Observable<Sale> {
    return this.http.post<Sale>(this.apiUrl, sale);
  }

  getSalesStats(): Observable<SalesStats> {
    return this.http.get<SalesStats>(`${this.apiUrl}/stats`);
  }

  getSalesByPeriod(start: string, end: string): Observable<Sale[]> {
    return this.http.get<Sale[]>(`${this.apiUrl}/period?start=${start}&end=${end}`);
  }
}

