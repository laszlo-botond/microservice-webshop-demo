import { useState } from "react";

interface Props {
  // product: string;

  onSubmit: (rating: number, comment: string) => void;
}

export default function ReviewForm({ /*product,*/ onSubmit }: Props) {
  const [rating, setRating] = useState(5);

  const [comment, setComment] = useState("");

  return (
    <div className="review-form">
      <h4>Write Review</h4>

      <select value={rating} onChange={(e) => setRating(Number(e.target.value))}>
        {[1, 2, 3, 4, 5].map((n) => (
          <option key={n} value={n}>
            {n}
          </option>
        ))}
      </select>

      <textarea
        placeholder="Review..."
        value={comment}
        onChange={(e) => setComment(e.target.value)}
      />

      <button
        onClick={() => {
          onSubmit(rating, comment);

          setComment("");
        }}
      >
        Submit Review
      </button>
    </div>
  );
}
