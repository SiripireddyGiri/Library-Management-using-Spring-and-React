import React from "react";
import "../css/Header.css";

export default function Header() {
  return (
    <header className="header">
      <h1>📚 Book Management System</h1>
      <nav className="navbar">
        <a href="/">Home</a>
        <a href="#books">Books</a>
        <a href="#contact">Contact</a>
      </nav>
    </header>
  );
}
