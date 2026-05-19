import BookCard from "../components/BookCard";
import { createOrder } from "../api/orderApi";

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

export default function HomePageOld() {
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
    <div>
      <h2>Available Books</h2>

      <div className="book-grid">
        {books.map((book) => (
          <BookCard
            key={book.title}
            title={book.title}
            author={book.author}
            image={book.image}
            onOrder={handleOrder}
          />
        ))}
      </div>
    </div>
  );
}
