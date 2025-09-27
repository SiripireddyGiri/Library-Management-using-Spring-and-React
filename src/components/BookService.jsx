import React, { useEffect, useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";
import "../css/BookService.css";

export default function BookService() {
  const API_URL = import.meta.env.VITE_API_URL;

  const [books, setBooks] = useState([]);
  const [book, setBook] = useState({
    id: "",
    title: "",
    author: "",
    price: "",
    publishedYear: "",
    genre: "",
    availability: true,
  });

  const [searchId, setSearchId] = useState("");

  useEffect(() => {
    fetchBooks();
  }, []);

  // Fetch all books
  const fetchBooks = () => {
    axios
      .get(API_URL)
      .then((res) => setBooks(res.data.data))
      .catch(() => toast.error("Failed to fetch books"));
  };

  // Fetch book by ID
  const fetchBookById = () => {
    if (!searchId) return toast.warning("Please enter an ID");
    axios
      .get(`${API_URL}/${searchId}`)
      .then((res) => {
        if (res.data.data) {
          setBook(res.data.data);
          toast.success("Book found!");
        }
      })
      .catch(() => toast.error(`Book with ID ${searchId} not found`));
  };

  // Handle input changes
  const handleChange = (e) => {
    setBook({ ...book, [e.target.name]: e.target.value });
  };

  // Add book
  const addBook = (e) => {
    e.preventDefault();
    axios
      .post(API_URL, book)
      .then(() => {
        fetchBooks();
        resetForm();
        toast.success("Book added successfully!");
      })
      .catch(() => toast.error("Failed to add book"));
  };

  // Update book
  const updateBook = (e) => {
    e.preventDefault();
    axios
      .put(`${API_URL}/${book.id}`, book)
      .then(() => {
        fetchBooks();
        resetForm();
        toast.info("Book updated successfully!");
      })
      .catch(() => toast.error("Failed to update book"));
  };

  // Delete book
  const deleteBook = (id) => {
    axios
      .delete(`${API_URL}/${id}`)
      .then(() => {
        fetchBooks();
        toast.success("Book deleted successfully!");
      })
      .catch(() => toast.error("Failed to delete book"));
  };

  const editBook = (b) => setBook(b);

  const resetForm = () => {
    setBook({
      id: "",
      title: "",
      author: "",
      price: "",
      publishedYear: "",
      genre: "",
      availability: true,
    });
  };

  return (
    <div className="book-service" id="books">
      <h2>📖 Manage Books</h2>

      {/* Book Form */}
      <form onSubmit={book.id ? updateBook : addBook} className="book-form">
        <input name="title" placeholder="Title" value={book.title} onChange={handleChange} required />
        <input name="author" placeholder="Author" value={book.author} onChange={handleChange} required />
        <input name="price" placeholder="Price" type="number" value={book.price} onChange={handleChange} />
        <input name="publishedYear" placeholder="Year" type="number" value={book.publishedYear} onChange={handleChange} />
        <input name="genre" placeholder="Genre" value={book.genre} onChange={handleChange} />

        <button type="submit">{book.id ? "Update Book" : "Add Book"}</button>
        <button type="button" onClick={resetForm} className="reset-btn">Reset</button>
      </form>

      {/* Search by ID */}
      <div className="search-section">
        <input
          type="number"
          placeholder="Search by Book ID"
          value={searchId}
          onChange={(e) => setSearchId(e.target.value)}
        />
        <button onClick={fetchBookById}>🔍 Search</button>
      </div>

      {/* Book List */}
      <ul>
        {books.map((b) => (
          <li key={b.id}>
            <div>
              <b>{b.title}</b> by {b.author} — ₹{b.price} ({b.publishedYear})
            </div>
            <div className="actions">
              <button onClick={() => editBook(b)}>✏️ Edit</button>
              <button onClick={() => deleteBook(b.id)}>🗑️ Delete</button>
            </div>
          </li>
        ))}
      </ul>
    </div>
  );
}
