import { Injectable } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { filter } from 'rxjs/operators';

declare let gtag: Function;

@Injectable({
  providedIn: 'root'
})
export class GoogleAnalyticsService {

  constructor(private router: Router) { }

  public init(): void {
    this.listenForRouteChanges();
    
    // Log pour vérifier que GA fonctionne en localhost
    console.log('Google Analytics initialized');
  }

  private listenForRouteChanges(): void {
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe((event: any) => {
      if (typeof gtag !== 'undefined') {
        gtag('config', 'G-F02K2FQB2R', {
          'page_path': event.urlAfterRedirects
        });
        console.log('GA Page View:', event.urlAfterRedirects);
      }
    });
  }

  public sendEvent(eventName: string, eventParams: any = {}): void {
    if (typeof gtag !== 'undefined') {
      gtag('event', eventName, eventParams);
      console.log('GA Event:', eventName, eventParams);
    }
  }
}
