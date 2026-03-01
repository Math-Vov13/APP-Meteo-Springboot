import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { WeatherService } from './services/weather.service';
import { Weather } from './models/weather.model';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {
  title = 'Météo App';
  city: string = '';
  weather: Weather | null = null;
  loading: boolean = false;
  error: string = '';

  constructor(private weatherService: WeatherService) {}

  searchWeather(): void {
    if (!this.city.trim()) {
      this.error = 'Veuillez entrer une ville';
      return;
    }

    this.loading = true;
    this.error = '';
    this.weather = null;

    this.weatherService.getWeatherByCity(this.city).subscribe({
      next: (data) => {
        this.weather = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Ville non trouvée ou erreur de connexion';
        this.loading = false;
      }
    });
  }

  getWeatherIconUrl(icon: string): string {
    return `https://openweathermap.org/img/wn/${icon}@2x.png`;
  }

  getCurrentLocation(): void {
    if (navigator.geolocation) {
      this.loading = true;
      this.error = '';
      
      navigator.geolocation.getCurrentPosition(
        (position) => {
          this.weatherService
            .getWeatherByCoordinates(position.coords.latitude, position.coords.longitude)
            .subscribe({
              next: (data) => {
                this.weather = data;
                this.loading = false;
              },
              error: (err) => {
                this.error = 'Erreur lors de la récupération de la météo';
                this.loading = false;
              }
            });
        },
        (error) => {
          this.error = 'Impossible d\'obtenir votre position';
          this.loading = false;
        }
      );
    } else {
      this.error = 'La géolocalisation n\'est pas supportée par votre navigateur';
    }
  }
}
