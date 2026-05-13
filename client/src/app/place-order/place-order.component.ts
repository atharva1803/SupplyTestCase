import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpService } from '../../services/http.service';

@Component({
  selector: 'app-place-order',
  templateUrl: './place-order.component.html',
  styleUrls: ['./place-order.component.scss']
})
export class PlaceOrderComponent {
  itemForm: FormGroup;

  constructor(private fb: FormBuilder, private http: HttpService) {
    this.itemForm = this.fb.group({
      productId: ['', Validators.required],
      quantity: ['', Validators.required],
      userId: ['']
    });
  }

  onSubmit(): void {
    if (this.itemForm.invalid) return;
    const pid = this.itemForm.value.productId;
    const uid = this.itemForm.value.userId || 0;
    this.http.placeOrder(this.itemForm.value, pid, uid).subscribe();
  }
}