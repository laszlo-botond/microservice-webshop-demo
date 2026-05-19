import { useCallback, useEffect, useState } from "react";

import BookCard from "../components/BookCard";

import ReviewCard from "../components/ReviewCard";

import ReviewForm from "../components/ReviewForm";

import { createOrder } from "../api/orderApi";

// import { createOrder } from "../api/orderApi";

import { createReview, getReviews } from "../api/reviewApi";

import { Review } from "../types/Review";

const books = [
  {
    title: "Clean Code",
    author: "Robert C. Martin",
    image:
      "https://images-na.ssl-images-amazon.com/images/S/compressed.photo.goodreads.com/books/1436202607i/3735293.jpg",
  },
  {
    title: "Design Patterns",
    author: "Gang of Four",
    image:
      "https://images-na.ssl-images-amazon.com/images/S/compressed.photo.goodreads.com/books/1348027904i/85009.jpg",
  },
  {
    title: "Refactoring",
    author: "Martin Fowler",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1386925632i/44936.jpg",
  },
  {
    title: "Domain-Driven Design",
    author: "Eric Evans",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1287493789i/179133.jpg",
  },
  {
    title: "The Pragmatic Programmer",
    author: "Andrew Hunt",
    image:
      "https://images-na.ssl-images-amazon.com/images/S/compressed.photo.goodreads.com/books/1401432508i/4099.jpg",
  },
  {
    title: "Effective Java",
    author: "Joshua Bloch",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1513389229i/34927404.jpg",
  },
  {
    title: "Spring in Action",
    author: "Craig Walls",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1348797678i/428588.jpg",
  },
  {
    title: "Microservice Patterns",
    author: "Chris Richardson",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1487751473i/34372564.jpg",
  },
  {
    title: "Kubernetes Up & Running",
    author: "Kelsey Hightower",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1515495557i/26759355.jpg",
  },
  {
    title: "Building Microservices",
    author: "Sam Newman",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1403186979i/22512931.jpg",
  },
  {
    title: "Java Concurrency in Practice",
    author: "Brian Goetz",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1349044077i/127932.jpg",
  },
  {
    title: "Head First Design Patterns",
    author: "Eric Freeman",
    image:
      "https://m.media-amazon.com/images/S/compressed.photo.goodreads.com/books/1408309444i/58128.jpg",
  },
];

export default function HomePage() {
  const [reviews, setReviews] = useState<Review[]>([]);

  const loadReviews = useCallback(async () => {
    const data = await getReviews();
    setReviews(data);
  }, []);

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    loadReviews();

    const interval = setInterval(loadReviews, 3000);

    return () => clearInterval(interval);
  }, [loadReviews]);

  async function handleReview(
    product: string,

    rating: number,

    comment: string,
  ) {
    await createReview(product, rating, comment);

    await loadReviews();
  }

  async function handleOrder(title: string, amount: number) {
    try {
      await createOrder(title, amount);

      alert("Order submitted! You can track its status on the Orders page.");
    } catch (err) {
      console.error(err);
      alert("Failed to submit order");
    }
  }

  return (
    <div className="book-grid">
      {books.map((book) => (
        <div key={book.title} className="book-section">
          <BookCard
            title={book.title}
            author={book.author}
            image={book.image}
            onOrder={handleOrder}
          />

          <ReviewForm
            // product={product}

            onSubmit={(rating, comment) => handleReview(book.title, rating, comment)}
          />

          <div className="reviews-list">
            {reviews

              .filter((r) => r.product === book.title && r.status !== "REJECTED")

              .map((review) => (
                <ReviewCard key={review.id} review={review} />
              ))}
          </div>
        </div>
      ))}
    </div>
  );
}
