import { Link } from "react-router-dom";

import { Review } from "../types/Review";

import NotificationDropdown from "./NotificationDropdown";

interface Props {
  rejectedReviews: Review[];
}

export default function Navbar({ rejectedReviews }: Props) {
  return (
    <nav className="navbar">
      <h1>📚 Book Store</h1>

      <div className="nav-links">
        <Link to="/">Books</Link>

        <Link to="/orders">Orders</Link>

        <NotificationDropdown rejectedReviews={rejectedReviews} />
      </div>
    </nav>
  );
}
