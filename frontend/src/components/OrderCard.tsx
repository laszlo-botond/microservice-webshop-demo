import { Order } from "../types/Order";

type Props = {
  order: Order;
};

export default function OrderCard({ order }: Props) {
  return (
    <div className="order-card">
      <h3>{order.product}</h3>

      <p>Quantity: {order.amount}</p>

      <p>
        Status:
        <strong> {order.status}</strong>
      </p>
    </div>
  );
}
