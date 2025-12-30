export interface RegisterRequest {
  nomMagasin: string;
  nomProprietaire: string;
  email: string;
  motDePasse: string;
}

export interface LoginRequest {
  email: string;
  motDePasse: string;
}

export interface AuthResponse {
  token: string;
  hanoutId: number;
  nomMagasin: string;
  email: string;
  message?: string;
}

export interface User {
  hanoutId: number;
  nomMagasin: string;
  email: string;
}

