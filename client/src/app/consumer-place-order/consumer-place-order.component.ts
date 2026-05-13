import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpService } from '../../services/http.service';

@Component({
  selector: 'app-consumer-place-order',
  templateUrl: './consumer-place-order.component.html'
})
export class ConsumerPlaceOrderComponent {

  itemForm: FormGroup;

  constructor(private fb: FormBuilder, private http: HttpService) {
    this.itemForm = this.fb.group({
      productId: ['', Validators.required],
      quantity: ['', Validators.required],
      userId: ['', Validators.required]
    });
  }

  onSubmit() {
    const { productId, userId } = this.itemForm.value;
    this.http.consumerPlaceOrder(this.itemForm.value, productId, userId).subscribe();
  }
}