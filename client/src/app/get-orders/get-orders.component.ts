import { Component, OnInit } from '@angular/core';
import { HttpService } from '../../services/http.service';

@Component({
  selector: 'app-get-orders',
  templateUrl: './get-orders.component.html'
})
export class GetOrdersComponent implements OnInit {

  orders: any[] = [];
  userId: number = 0;

  constructor(private http: HttpService) {}

  ngOnInit(): void {
    this.http.getOrderByWholesalers(this.userId).subscribe(res => {
      this.orders = res as any[];
    });
  }
}