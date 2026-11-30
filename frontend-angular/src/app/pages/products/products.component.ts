import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './products.component.html'
})
export class ProductsComponent implements OnInit {

  products: any[] = [];
  categories: any[] = [];

  selectedId = '';

  statuses = [
    'DISPONIBLE', 'RUPTURE', 'PRODUCTION', 'ABANDON'
  ];

  form = {
    name: '',
    price: 0,
    quantity: 0,
    status: 'DISPONIBLE',
    categoryId: ''
  };

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.load();

    this.api.getAll('categories').subscribe(data =>
      this.categories = data
    );
  }

  load() {
    this.api.getAll('products').subscribe(data =>
      this.products = data
    );
  }

  save() {
    const request = this.selectedId
      ? this.api.update('products', this.selectedId, this.form)
      : this.api.create('products', this.form);

    request.subscribe(() => {
      this.selectedId = '';

      this.form = {
        name: '', price: 0, quantity: 0,
        status: 'DISPONIBLE', categoryId: ''
      };

      setTimeout(() => this.load(), 1000);
    });
  }

  edit(product: any) {
    this.selectedId = product.id;

    this.form = {
      name: product.name,
      price: product.price,
      quantity: product.quantity,
      status: product.status,
      categoryId: product.categoryId
    };
  }

  remove(id: string) {
    this.api.delete('products', id).subscribe(() =>
      setTimeout(() => this.load(), 1000)
    );
  }

  categoryName(id: string) {
    return this.categories.find(c => c.id === id)?.name || id;
  }
}
