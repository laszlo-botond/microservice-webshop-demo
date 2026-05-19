import axios from "axios";
import { Order } from "../types/Order";

const API_URL = import.meta.env.VITE_ORDER_API_URL;

export async function createOrder(product: string, amount: number): Promise<void> {
  await axios.post(API_URL, {
    product,
    amount,
  });
}

export async function getOrders(): Promise<Order[]> {
  const response = await axios.get<Order[]>(API_URL);

  return response.data;
}
