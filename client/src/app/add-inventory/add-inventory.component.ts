import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpService } from '../../services/http.service';

@Component({
  selector: 'app-add-inventory',
  templateUrl: './add-inventory.component.html',
  styleUrls: ['./add-inventory.component.scss']
})
export class AddInventoryComponent {
  itemForm: FormGroup;

  constructor(private fb: FormBuilder, private http: HttpService) {
    this.itemForm = this.fb.group({
      stockQuantity: ['', Validators.required],
      productId: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.itemForm.invalid) return;
    this.http.addInventory(this.itemForm.value, this.itemForm.value.productId).subscribe();
  }
}