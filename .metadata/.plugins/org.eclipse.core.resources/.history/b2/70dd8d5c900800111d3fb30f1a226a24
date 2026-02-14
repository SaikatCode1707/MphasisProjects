package app.mgmt.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import app.mgmt.book.dao.BookDao;
import app.mgmt.book.model.Book;

@Controller
public class NavigationController {
	
	@Autowired
	BookDao bookDao;
	
	@GetMapping("/")
	public String openBookDashboard(Model model) {
		
		System.out.println("\n openBookDashBoard() is called");
		List<Book> books = bookDao.getAllBooks();
		model.addAttribute("books",books);
		return "book_dashboard";
	}
	
	@GetMapping("/openAddBookPage")
	public String openAddBookPage() {
		
		System.out.println("\n openAddBookPage() is called");
		return "book_add";
	}
}
