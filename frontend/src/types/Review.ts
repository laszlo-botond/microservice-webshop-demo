export type Review = {
  id: number;

  product: string;

  rating: number;

  comment: string;

  status: "PENDING" | "APPROVED" | "REJECTED";
};
