package jsp.Springboot.service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.Springboot.dao.BookDao;
import jsp.Springboot.dto.ResponseStructure;
import jsp.Springboot.entity.Book;
import jsp.Springboot.exception.IdNotFoundException;
import jsp.Springboot.exception.NoRecordAvailableException;

@Service
public class BookService {

	@Autowired
	private BookDao bookDao; //for connecting book dao to service layer
	
	
	//for inserting a record
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book)
	{
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Record is saved");
		response.setData(bookDao.saveBook(book));
		
		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.CREATED);
	}
	
	//for fetching all record
	public  ResponseEntity<ResponseStructure<List<Book>>>  getAllBooks()
	{
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Record Found");
		response.setData(bookDao.fetchAll());
		
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	}
	
	
	//get book by id
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable int id) {
        ResponseStructure<Book> response = new ResponseStructure<>();
        Optional<Book> opt = bookDao.getBookById(id);

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Found");
            response.setData(opt.get());
            return ResponseEntity.ok(response);
        } else {
//            response.setStatusCode(HttpStatus.NOT_FOUND.value());
//            response.setMessage("Record Not Found");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        	throw new IdNotFoundException("Record with id: "+ id +" is not available");
        }
    }
	
	//delete book
	public ResponseEntity<ResponseStructure<Book>> deleteBook(@PathVariable Integer id) {
        ResponseStructure<Book> response = new ResponseStructure<>();
        Optional<Book> opt = bookDao.getBookById(id);

        if (opt.isPresent()) {
            bookDao.deleteBook(opt.get());
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Deleted Successfully");
            response.setData(opt.get());
            return ResponseEntity.ok(response);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Record Not Found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

	//update book
	public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
        ResponseStructure<Book> response = new ResponseStructure<>();
        Optional<Book> opt = bookDao.getBookById(book.getId());

        if (opt.isPresent()) {
            Book updatedBook = bookDao.saveBook(book);
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Updated");
            response.setData(updatedBook);
            return ResponseEntity.ok(response);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Id Not Found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
	
	//get book by author
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author)
    {
    	List<Book> books=bookDao.findByAuthor(author);
    	ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
    	if(!books.isEmpty())
    	{
    		response.setStatusCode(HttpStatus.OK.value());
    		response.setMessage("Book records retrived");
    		response.setData(books);
    		
    		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
    	}
    	else
    	{
    		throw new NoRecordAvailableException("NO Author found naming :"+author);
    	}
    }

	//get book by price
	public ResponseEntity<ResponseStructure<List<Book>>> getBookPrice(@PathVariable double price)
    {
    	List<Book> books=bookDao.findBookByGreaterthan(price);
    	ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
    	if(!books.isEmpty())
    	{
    		response.setStatusCode(HttpStatus.OK.value());
    		response.setMessage("Book records retrived");
    		response.setData(books);
    		
    		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
    	}
    	else
    	{
    		throw new NoRecordAvailableException("NO Book found price greater than :"+price);
    	}
    }
	
	//get book between
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookBetween(
	        @PathVariable double first,
	        @PathVariable double second) {

	    List<Book> books = bookDao.findBookBetweenFirstAndSecond(first, second);
	    ResponseStructure<List<Book>> response = new ResponseStructure<>();

	    if (!books.isEmpty()) {
	        response.setStatusCode(HttpStatus.OK.value());
	        response.setMessage("Book records retrieved");
	        response.setData(books);
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } else {
	        throw new NoRecordAvailableException(
	            "NO Book found between : " + first + " and " + second
	        );
	    }
	}

	//pagination
			public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(int pageNumber , int pageSize)
			{
				Page<Book> pages = bookDao.getBookByPagination(pageNumber, pageSize);
				ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
				
				if(!pages.isEmpty())
				{
					response.setStatusCode(HttpStatus.OK.value());
					response.setMessage("book records retrive");
					response.setData(pages);
					
					return new ResponseEntity<ResponseStructure<Page<Book>>>(response,HttpStatus.OK);
				}
				else
				{
					throw new NoRecordAvailableException("no records");
				}
			}
			
	//sorting
			public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(String field)
			{
				ResponseStructure<List<Book>> response = new ResponseStructure<>();
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("book records retrive");
				response.setData(bookDao.getBookBySorting(field));
				
				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
			}
			
	//paging and sorting		
			public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field)
			{
				Page<Book> pages=bookDao.getBookByPaginationAndSorting(pageNumber, pageSize, field);
				ResponseStructure<Page<Book>> response=new ResponseStructure<Page<Book>>();
				if(!pages.isEmpty())
				{
					response.setStatusCode(HttpStatus.OK.value());
					response.setMessage("Books are retrieved and sorted");
					response.setData(pages);
					return new ResponseEntity<ResponseStructure<Page<Book>>>(response,HttpStatus.OK);
				}
				else
				{
					throw new NoRecordAvailableException("No record found with the page number "+pageNumber+"and records "+pageSize+"in the field"+field);
				}
			}
	
}
