import React from "react";
import "../css/Footer.css";

export default function Footer() {
  return (
    <footer className="footer" id="contact">
      <p>📘 Book Management System</p>
      <p>
        <b>Developed By:</b>Siripireddy Giri 
      </p>
      <p>
        <b>Email:</b> Siripireddygirikumar3@email.com | 
        <b> Phone:</b> +91-9380154162
      </p>
      <p>© {new Date().getFullYear()} All Rights Reserved..</p>
    </footer>
  );
}
