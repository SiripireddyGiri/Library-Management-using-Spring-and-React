package jsp.Springboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.Springboot.dto.ResponseStructure;
import jsp.Springboot.entity.Book;
import jsp.Springboot.service.BookService;

@RestController
@RequestMapping("/book")

public class BookController {
    
    @Autowired
    private BookService bookService;

    // Create book
    @PostMapping
    public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    // Get all books
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    // Update book by ID
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> updateBook(
            @PathVariable Integer id, @RequestBody Book book) {
        book.setId(id);
        return bookService.updateBook(book);
    }

    // Delete book by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> deleteBook(@PathVariable Integer id) {
        return bookService.deleteBook(id);
    }

    // Get books by author
    @GetMapping("/author/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author) {
        return bookService.getBookByAuthor(author);
    }

    // Get books by exact price
    @GetMapping("/price/{price}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookPrice(@PathVariable double price) {
        return bookService.getBookPrice(price);
    }

    // Get books between price range
    @GetMapping("/priceBetween/{first}/{second}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookBetween(
            @PathVariable double first, @PathVariable double second) {
        return bookService.getBookBetween(first, second);
    }

    // Get books by pagination
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(
            @PathVariable int pageNumber, @PathVariable int pageSize) {
        return bookService.getBookByPagination(pageNumber, pageSize);
    }

    // Get books by sorting
    @GetMapping("/sort/{field}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String field) {
        return bookService.getBookBySorting(field);
    }

    // Get books by pagination + sorting
    @GetMapping("/pageAndSort/{pageNumber}/{pageSize}/{field}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(
            @PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field) {
        return bookService.getBookByPaginationAndSorting(pageNumber, pageSize, field);
    }
}
