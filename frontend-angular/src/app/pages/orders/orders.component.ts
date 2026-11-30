import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-orders',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './orders.component.html'
})
export class OrdersComponent implements OnInit {

  orders: any[] = [];
  customers: any[] = [];
  products: any[] = [];

  statuses = [
    'CREE', 'ACTIVEE', 'ABANDONNEE',
    'PREPARATION', 'EXPEDIEE', 'LIVREE'
  ];

  form = {
    customerId: '',
    deliveryDate: '',
    deliveryAddress: '',
    items: [] as any[]
  };

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.load();

    this.api.getAll('customers').subscribe(data =>
      this.customers = data
    );

    this.api.getAll('products').subscribe(data =>
      this.products = data
    );

    this.addItem();
  }

  load() {
    this.api.getAll('orders').subscribe(data =>
      this.orders = data
    );
  }

  addItem() {
    this.form.items.push({
      productId: '',
      quantity: 1,
      unitPrice: 0,
      discount: 0
    });
  }

  removeItem(index: number) {
    this.form.items.splice(index, 1);
  }

  selectProduct(item: any) {
    const product = this.products.find(
      p => p.id === item.productId
    );

    item.unitPrice = product?.price || 0;
  }

  get total() {
    return this.form.items.reduce(
      (sum, item) => sum + item.quantity *
        item.unitPrice * (1 - item.discount / 100), 0
    );
  }

  save() {
    this.api.create('orders', this.form).subscribe(() => {
      this.form = {
        customerId: '',
        deliveryDate: '',
        deliveryAddress: '',
        items: []
      };

      this.addItem();
      setTimeout(() => this.load(), 1000);
    });
  }

  updateStatus(id: string, status: string) {
    this.api.updateOrderStatus(id, status).subscribe(() =>
      setTimeout(() => this.load(), 1000)
    );
  }

  customerName(id: string) {
    return this.customers.find(c => c.id === id)?.name || id;
  }
}
