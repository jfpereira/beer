import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Beer {
  idBeer?: number;
  name: string;
  type: string;
}

@Injectable({
  providedIn: 'root'
})
export class BeerService {
  private baseUrl = 'http://localhost:8080/beer';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Beer[]> {
    return this.http.get<Beer[]>(this.baseUrl);
  }

  getById(id: number): Observable<Beer> {
    return this.http.get<Beer>(`${this.baseUrl}/${id}`);
  }

  create(beer: Beer): Observable<Beer> {
    return this.http.post<Beer>(this.baseUrl, beer);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
