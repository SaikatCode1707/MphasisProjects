package app.mgmt.book.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import app.mgmt.book.dao.BookDao;
import app.mgmt.book.model.Book;

@Controller
@RequestMapping("/book")
public class BookController {

	@Autowired
	BookDao bookDao;

//	@PostMapping("/add")
//	public ModelAndView addBook(
//			@RequestParam("book_name") String book_name,
//			@RequestParam("book_price") String book_price,
//			@RequestParam("no_of_copies") String no_of_copies,
//			@RequestParam("date_of_publication") String date_of_publication,
//			ModelAndView mView
//	) {
//		
//		System.out.println(book_name+" | "+book_price+" | "+no_of_copies+" | "+date_of_publication);
//		Book book = new Book();
//		book.setBookName(book_name);
//		book.setBookPrice(Double.parseDouble(book_price));
//		book.setNoOfCopies(Integer.parseInt(no_of_copies));
//		book.setDateOfPublication(Date.valueOf(date_of_publication));
//		
//		int numberOfCopies = Integer.parseInt(no_of_copies);
//		book.setInStock(numberOfCopies > 0);
//		
//		int res = bookDao.insertBook(book);
//		System.out.println("Result = "+res);
//		if(res > 0){
//			List<Book> books = bookDao.getAllBooks();
//			mView.addObject("books",books);
//			mView.addObject("message","Book added successfully");
//			mView.setViewName("book_dashboard");
//		}
//		else {
//			mView.addObject("message","Book can't be added");
//			mView.setViewName("book_add");
//		}
//		return mView;
//	}

	@PostMapping("/add")
	public ModelAndView addBook(@RequestParam("book_name") String book_name,
			@RequestParam("book_price") double book_price, @RequestParam("no_of_copies") int no_of_copies,
			@RequestParam("date_of_publication") Date date_of_publication, ModelAndView mView) {

		System.out.println(book_name + " | " + book_price + " | " + no_of_copies + " | " + date_of_publication);
		Book book = new Book();
		book.setBookName(book_name);
		book.setBookPrice(book_price);
		book.setNoOfCopies(no_of_copies);
		book.setDateOfPublication(date_of_publication);
		book.setInStock(no_of_copies > 0);

		int res = bookDao.insertBook(book);
		System.out.println("Result = " + res);
		if (res > 0) {
			List<Book> books = bookDao.getAllBooks();
			mView.addObject("books", books);
			mView.addObject("message", "Book added successfully");
			mView.setViewName("book_dashboard");
		} else {
			mView.addObject("message", "Book can't be added");
			mView.setViewName("book_add");
		}
		return mView;
	}

	@GetMapping("/delete/{id}")
	public ModelAndView deleteBook(@PathVariable int id, ModelAndView mView) {

		mView.setViewName("book_dashboard");
		int res = bookDao.deleteOneBookById(id);

		List<Book> books = bookDao.getAllBooks();
		mView.addObject("books", books);

		if (res == 1) {
			mView.addObject("message", "Book deleted successfully");
		} else {
			mView.addObject("message", "Book not deleted");
		}

		return mView;
	}

	@PostMapping("/update")
	public ModelAndView updateBook(@ModelAttribute Book book, ModelAndView mView) {
		
		String dest = "";
		System.out.println("I am in BookController update function : " + book);

		book.setInStock(book.getNoOfCopies() > 0);
		boolean res = bookDao.modifyBook(book);

		if (res) {
			dest = "book_dashboard";
			List<Book> books = bookDao.getAllBooks();
			mView.addObject("books", books);
			mView.addObject("message", "Book updated successfully");
		} else {
			dest = "book_update";
			mView.addObject("book", book);
			mView.addObject("message", "Book not updated , try again");
		}

		mView.setViewName(dest);
		return mView;
	}
}
