import { Review } from "../types/Review";

interface Props {
  rejectedReviews: Review[];
}

export default function NotificationDropdown({ rejectedReviews }: Props) {
  return (
    <div className="notification-wrapper">
      <button className="notification-btn">
        🔔 Notifications
        {rejectedReviews.length > 0 && <span className="badge">{rejectedReviews.length}</span>}
      </button>

      <div className="notification-dropdown">
        {rejectedReviews.length === 0 && <p>No rejected reviews</p>}

        {rejectedReviews.map((review) => (
          <div key={review.id} className="notification-item">
            <strong>Review rejected:</strong>

            <p>
              [{review.product}] {review.comment}
            </p>

            <small>Reason: That book is not yet bought.</small>
          </div>
        ))}
      </div>
    </div>
  );
}
