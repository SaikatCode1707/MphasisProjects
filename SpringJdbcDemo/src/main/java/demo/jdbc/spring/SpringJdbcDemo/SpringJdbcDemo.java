package demo.jdbc.spring.SpringJdbcDemo;

import java.sql.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import demo.jdbc.spring.dao.BookDao;
import demo.jdbc.spring.dao.BookDaoImpl;
import demo.jdbc.spring.dao.model.Book;

public class SpringJdbcDemo 
{
    public static void main( String[] args )
    {
        ApplicationContext context = null;
        //reading XML config file
//        context = new ClassPathXmlApplicationContext("demo/jdbc/spring/SpringJdbcDemo/spring.xml");
        context = new AnnotationConfigApplicationContext(JavaConfigurationFile.class);
        BookDao bookDao = context.getBean(BookDaoImpl.class);
        
//      try {
//			bookDao.createSchema();
//			System.out.println("Schema created successfully");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
        
//        try {
//			bookDao.createTable();
//			System.out.println("Table created successfully");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
        
        
//        try {
//        	int n = bookDao.insertBook(new Book("Operating System",700,30,false,Date.valueOf("2022-03-04")));
//        	if(n == 1)System.out.println("Book inserted successfully");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
        
        
//        
//        try {
//			Book book1 = bookDao.getOneBook(1);
//			System.out.println("Get a bookby ID : "+book1);
//			
//			Book book2 = bookDao.getOneBook("Operating System");
//			System.out.println("Get a book by Name : "+book2);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
        
//        try {
//			List<Book> books = bookDao.getAllBooks();
//			System.out.println("All books fetched successfully");
//			System.out.println(books);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
        
//        try {
//			Book book = new Book();
//			book.setBookId(2);
//			book.setNoOfCopies(300);
//			book.setInStock(true);
//			
//			if(bookDao.modifyBook(book)) {
//				System.out.println("Book updated successfully");
//			}
//		} catch (Exception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}
        
        try {
			int res = bookDao.deleteOneBookById(1);
			System.out.println("Result = "+res);
			System.out.println("Book Deleted sucessfully");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
    }
}
