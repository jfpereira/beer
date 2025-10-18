import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {BeerComponent} from './beer/beer.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, BeerComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('beer-frontend');
}
