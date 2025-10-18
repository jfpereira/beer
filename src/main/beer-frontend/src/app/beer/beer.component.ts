import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Beer, BeerService } from './beer.service';

@Component({
  selector: 'app-beer',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './beer.component.html',
  styleUrls: ['./beer.component.css']
})
export class BeerComponent implements OnInit {
  beers: Beer[] = [];
  newBeer: Beer = { name: '', type: '' };
  beerById?: Beer;
  searchId: number | null = null;
  message: string = '';

  constructor(private beerService: BeerService) {}

  ngOnInit(): void {
    this.loadBeers();
  }

  loadBeers(): void {
    this.beerService.getAll().subscribe({
      next: data => this.beers = data,
      error: () => this.message = 'Erro ao carregar cervejas'
    });
  }

  addBeer(): void {
    this.beerService.create(this.newBeer).subscribe({
      next: () => {
        this.message = 'Cerveja adicionada!';
        this.newBeer = { name: '', type: '' };
        this.loadBeers();
      },
      error: () => this.message = 'Erro ao adicionar cerveja'
    });
  }

  searchBeer(): void {
    if (!this.searchId) return;
    this.beerService.getById(this.searchId).subscribe({
      next: data => this.beerById = data,
      error: () => this.message = 'Cerveja não encontrada'
    });
  }

  deleteBeer(id: number): void {
    if (!confirm('Tens a certeza que queres eliminar esta cerveja?')) return;
    this.beerService.delete(id).subscribe({
      next: () => {
        this.message = 'Cerveja eliminada!';
        this.loadBeers();
      },
      error: () => this.message = 'Erro ao eliminar'
    });
  }
}
