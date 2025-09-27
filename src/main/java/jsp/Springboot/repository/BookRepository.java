package jsp.Springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.Springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> 
{
   
	//custom method by using naming convention
	List<Book> findByAuthor(String author);
	
	List<Book> findByPriceGreaterThan(double price);
	
	List<Book> findByPriceBetween(double startPrice, double endPrice);
	
	//custom method by using @Query
	
	//fetch book based on year
	@Query("select b from Book b where b.publishedYear=2008")
	List<Book> getBookByPublishedYear();
	
	@Query("select b from Book b where b.availability=?1")
	List<Book> getBookByAvailability(boolean availability);
	
	@Query("select b from Book b where b.genre =:genre")
	List<Book> getBookByGenre(String genre);
} 
