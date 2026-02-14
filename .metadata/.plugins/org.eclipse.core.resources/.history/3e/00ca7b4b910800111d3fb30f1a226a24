package app.mgmt.book.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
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
	
	@PostMapping("/add")
	public ModelAndView getBook(

			@RequestParam("book_name") String book_name,
			@RequestParam("book_price") String book_price,
			@RequestParam("no_of_copies") String no_of_copies,
			@RequestParam("date_of_publication") String date_of_publication,
			ModelAndView mView
	) {
		
		System.out.println(book_name+" | "+book_price+" | "+no_of_copies+" | "+date_of_publication);
		Book book = new Book();
		book.setBookName(book_name);
		book.setBookPrice(Double.parseDouble(book_price));
		book.setNoOfCopies(Integer.parseInt(no_of_copies));
		book.setDateOfPublication(Date.valueOf(date_of_publication));
		
		int numberOfCopies = Integer.parseInt(no_of_copies);
		book.setInStock(numberOfCopies > 0);
		
		int res = bookDao.insertBook(book);
		System.out.println("Result = "+res);
		if(res > 0){
			List<Book> books = bookDao.getAllBooks();
			mView.addObject("books",books);
			mView.addObject("message","Book added successfully");
			mView.setViewName("book_dashboard");
		}
		else {
			mView.addObject("message","Book can't be added");
			mView.setViewName("book_add");
		}
		return mView;
	}
}
