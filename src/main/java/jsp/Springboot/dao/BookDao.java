package jsp.Springboot.dao;

import jsp.Springboot.entity.Book;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import jsp.Springboot.repository.BookRepository;

@Repository
public class BookDao 
{
	@Autowired
    private BookRepository bookRepository;
	
	public Book saveBook(Book book)
	{
		return bookRepository.save(book);
	}
	
	public List<Book> fetchAll()
	{
		return bookRepository.findAll();
	}
	
	   //getBookbyID
		public Optional<Book> getBookById(int id)
		{
			return bookRepository.findById(id);
		}
		
		//delete
		public void deleteBook(Book book)
		{
			bookRepository.delete(book);
		}
		
		//update
		public Book updateBook(Book book)
		{
			return bookRepository.save(book);
		}
		
		//author by author name
		public List<Book> findByAuthor(String author)
		{
			return bookRepository.findByAuthor(author);
		}
		
		//get book by price greater than
		public List<Book> findBookByGreaterthan(double price)
		{
			return bookRepository.findByPriceGreaterThan(price);
		}
		
		//get book price between first and second
		public List<Book> findBookBetweenFirstAndSecond(double first,double second)
		{
			return bookRepository.findByPriceBetween(first,second);
		}

		//pagination
		public Page<Book> getBookByPagination(int pageNumber , int pageSize)
		{
			return bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
		}
		
		//sorting 
		public List<Book> getBookBySorting(String field)
		{
			return bookRepository.findAll(Sort.by(field).ascending());
		}
		
		//sorting and Paging
		public Page<Book> getBookByPaginationAndSorting(int pageNumber , int pageSize ,String field)
		{
			return bookRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));
		}
		
}


