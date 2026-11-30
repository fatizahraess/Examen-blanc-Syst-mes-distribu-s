import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customers.component.html'
})
export class CustomersComponent implements OnInit {

  customers: any[] = [];
  selectedId = '';

  form = {
    name: '',
    address: '',
    email: '',
    phone: ''
  };

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.api.getAll('customers').subscribe(data => {
      this.customers = data;
    });
  }

  save() {
    const request = this.selectedId
      ? this.api.update('customers', this.selectedId, this.form)
      : this.api.create('customers', this.form);

    request.subscribe(() => {
      this.selectedId = '';
      this.form = {
        name: '', address: '', email: '', phone: ''
      };
      setTimeout(() => this.load(), 1000);
    });
  }

  edit(customer: any) {
    this.selectedId = customer.id;
    this.form = {
      name: customer.name,
      address: customer.address,
      email: customer.email,
      phone: customer.phone
    };
  }

  remove(id: string) {
    this.api.delete('customers', id).subscribe(() =>
      setTimeout(() => this.load(), 1000)
    );
  }
}
