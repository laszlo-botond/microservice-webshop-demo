import axios from "axios";

import { Review } from "../types/Review";

const API_URL = import.meta.env.VITE_REVIEW_API_URL;

export async function getReviews(): Promise<Review[]> {
  const response = await axios.get<Review[]>(API_URL);

  return response.data;
}

export async function createReview(
  product: string,

  rating: number,

  comment: string,
): Promise<void> {
  await axios.post(API_URL, {
    product,
    rating,
    comment,
  });
}
