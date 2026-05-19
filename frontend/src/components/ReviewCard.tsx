import { Review } from "../types/Review";

interface Props {
  review: Review;
}

export default function ReviewCard({ review }: Props) {
  return (
    <div className="review-card">
      <div className="review-header">
        <h3>{review.product}</h3>

        <span className={`review-status ${review.status}`}>{review.status}</span>
      </div>

      <p>Rating: ⭐ {review.rating}/5</p>

      <p>{review.comment}</p>
    </div>
  );
}
