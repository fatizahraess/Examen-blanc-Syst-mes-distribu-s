import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-categories',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './categories.component.html'
})
export class CategoriesComponent implements OnInit {

  categories: any[] = [];
  selectedId = '';

  form = {
    name: '',
    description: ''
  };

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.api.getAll('categories').subscribe(data =>
      this.categories = data
    );
  }

  save() {
    const request = this.selectedId
      ? this.api.update('categories', this.selectedId, this.form)
      : this.api.create('categories', this.form);

    request.subscribe(() => {
      this.selectedId = '';
      this.form = { name: '', description: '' };
      setTimeout(() => this.load(), 1000);
    });
  }

  edit(category: any) {
    this.selectedId = category.id;
    this.form = {
      name: category.name,
      description: category.description
    };
  }
}
