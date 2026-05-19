import { useState } from "react";

interface Props {
  title: string;
  author: string;
  image: string;
  onOrder: (title: string, amount: number) => void;
}

export default function BookCard({ title, author, image, onOrder }: Props) {
  const [amount, setAmount] = useState(1);

  return (
    <div className="book-card">
      <img src={image} alt={title} />

      <h2 style={{ height: "60px" }}>{title}</h2>

      <p>{author}</p>

      <input
        type="number"
        min={1}
        value={amount}
        onChange={(e) => setAmount(Number(e.target.value))}
      />

      <button onClick={() => onOrder(title, amount)}>Order</button>
    </div>
  );
}
