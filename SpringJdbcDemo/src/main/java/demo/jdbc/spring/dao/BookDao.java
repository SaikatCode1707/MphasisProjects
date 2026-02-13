package demo.jdbc.spring.dao;

import java.util.List;

import demo.jdbc.spring.dao.model.Book;

public interface BookDao {
	
	void createSchema();
	
	void createTable();
	
	int insertBook(Book book);
	
	boolean modifyBook(Book book);
	
	Book getOneBook(int bookId);
	
	Book getOneBook(String bookName);
	
	List<Book> getAllBooks();
	
	int deleteOneBookById(int bookId);
}
