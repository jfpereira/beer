import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { BeerComponent } from './beer/beer.component';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter([{ path: '', component: BeerComponent }]),
    provideHttpClient(),
  ]
};
