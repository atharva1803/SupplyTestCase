import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { environment } from '../environments/environment';

@Injectable({ providedIn: 'root' })
export class HttpService {
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  private options() {
    const token = localStorage.getItem('token'); // tests set mockToken here
    let headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    if (token) headers = headers.set('Authorization', `Bearer ${token}`);
    return { headers };
  }

  // AUTH
  login(data: any) {
    return this.http.post(`${this.apiUrl}/api/user/login`, data, this.options());
  }
  Login(data: any) { return this.login(data); }

  registerUser(data: any) {
    return this.http.post(`${this.apiUrl}/api/user/register`, data, this.options());
  }
  register(data: any) { return this.registerUser(data); }

  // PRODUCTS
  getProductsByWholesaler() {
    return this.http.get(`${this.apiUrl}/api/wholesalers/products`, this.options());
  }

  getProductsByConsumers() {
    return this.http.get(`${this.apiUrl}/api/consumers/products`, this.options());
  }

  getProductsByManufacturer(manufacturerId: number) {
    return this.http.get(`${this.apiUrl}/api/manufacturers/products?manufacturerId=${manufacturerId}`, this.options());
  }

  createProduct(productDetails: any) {
    // IMPORTANT: don't include manufacturerId if undefined (tests check this)
    const body: any = { ...productDetails };
    if (body.manufacturerId === undefined) delete body.manufacturerId;
    return this.http.post(`${this.apiUrl}/api/manufacturers/product`, body, this.options());
  }

  updateProduct(productDetails: any, productId: number) {
    return this.http.put(`${this.apiUrl}/api/manufacturers/product/${productId}`, productDetails, this.options());
  }

  // ORDERS
  placeOrder(orderDetails: any, productId: number, userId: number) {
    return this.http.post(
      `${this.apiUrl}/api/wholesalers/order?productId=${productId}&userId=${userId}`,
      orderDetails,
      this.options()
    );
  }

  consumerPlaceOrder(orderDetails: any, productId: number, userId: number) {
    return this.http.post(
      `${this.apiUrl}/api/consumers/order?productId=${productId}&userId=${userId}`,
      orderDetails,
      this.options()
    );
  }

  getOrderByWholesalers(userId: number) {
    return this.http.get(`${this.apiUrl}/api/wholesalers/orders?userId=${userId}`, this.options());
  }

  getOrderConsumer(userId: number) {
    return this.http.get(`${this.apiUrl}/api/consumers/orders?userId=${userId}`, this.options());
  }

  updateOrderStatus(orderId: number, status: string) {
    return this.http.put(
      `${this.apiUrl}/api/wholesalers/order/${orderId}?status=${status}`,
      {},
      this.options()
    );
  }

  // INVENTORY
  addInventory(inventoryDetails: any, productId: number) {
    return this.http.post(
      `${this.apiUrl}/api/wholesalers/inventories?productId=${productId}`,
      inventoryDetails,
      this.options()
    );
  }

  // tests call updateInventory(75, 951) => stockQuantity first, inventoryId second
  updateInventory(a: number, b: number) {
    const stockQuantity = a;
    const inventoryId = b;
    return this.http.put(
      `${this.apiUrl}/api/wholesalers/inventories/${inventoryId}?stockQuantity=${stockQuantity}`,
      {},
      this.options()
    );
  }

  getInventoryByWholesalers(wholesalerId: number) {
    return this.http.get(`${this.apiUrl}/api/wholesalers/inventories?wholesalerId=${wholesalerId}`, this.options());
  }

  // FEEDBACK: tests expect userId as query param
  addConsumerFeedBack(orderId: number, userId: number, feedbackDetails: any) {
    return this.http.post(
      `${this.apiUrl}/api/consumers/order/${orderId}/feedback?userId=${userId}`,
      feedbackDetails,
      this.options()
    );
  }
}