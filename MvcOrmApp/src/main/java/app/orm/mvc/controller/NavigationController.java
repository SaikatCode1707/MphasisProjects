package app.orm.mvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import app.orm.mvc.dao.BookDao;
import app.orm.mvc.model.Book;


@Controller
public class NavigationController {

	@Autowired
	BookDao bookDao;

	@GetMapping("/")
	public String openBookDashboard(Model model) {

		List<Book> books = bookDao.getAllBooks();
		model.addAttribute("books", books);
		return "book_dashboard";
	}

	@GetMapping("/openAddBookPage")
	public String openAddBookPage() {

		return "book_add";
	}
	@GetMapping("/openUpdateBookPage")
	public ModelAndView openUpdateBookPage(
			@RequestParam("bookId") String bookId,
			ModelAndView mView
	) {		
		Book book = bookDao.getOneBook(Integer.parseInt(bookId));
		
		mView.setViewName("book_update");
		mView.addObject("book",book);
		return mView;
	}
}
