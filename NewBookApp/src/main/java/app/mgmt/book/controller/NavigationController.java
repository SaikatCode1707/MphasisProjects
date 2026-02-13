package app.mgmt.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import app.mgmt.book.dao.BookDao;
import app.mgmt.book.model.Book;

@Controller
public class NavigationController {
	
	@Autowired
	BookDao bookDao;
	
	@GetMapping("/")
	public String openBookDashboard() {
		
		System.out.println("\n openHomePage() is called");
//		List<Book> books = bookDao.getAllBooks();
//		System.out.println(books);
		return "book_dashboard";
	}
}
