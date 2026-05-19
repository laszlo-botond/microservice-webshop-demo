import { BrowserRouter, Routes, Route } from "react-router-dom";

import { useEffect, useState } from "react";

import Navbar from "./components/Navbar";

import HomePage from "./pages/HomePage";

import OrdersPage from "./pages/OrdersPage";

import { getReviews } from "./api/reviewApi";

import { Review } from "./types/Review";

export default function App() {
  const [reviews, setReviews] = useState<Review[]>([]);

  async function loadReviews() {
    const data = await getReviews();

    setReviews(data);
  }

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    loadReviews();

    const interval = setInterval(loadReviews, 3000);

    return () => clearInterval(interval);
  }, []);

  return (
    <BrowserRouter>
      <Navbar rejectedReviews={reviews.filter((r) => r.status === "REJECTED")} />

      <div className="container">
        <Routes>
          <Route path="/" element={<HomePage />} />

          <Route path="/orders" element={<OrdersPage />} />
        </Routes>
      </div>
    </BrowserRouter>
  );
}
