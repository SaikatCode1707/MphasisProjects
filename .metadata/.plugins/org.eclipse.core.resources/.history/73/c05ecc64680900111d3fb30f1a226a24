package app.orm.mvc.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

import app.orm.mvc.model.Book;

@Transactional
public class BookDaoImpl implements BookDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	
	
	
	
	@Override
	public int insertBook(Book book) {
		return (int)getSession().save(book);
	}

	@Override
	public boolean modifyBook(Book book) {
		getSession().update(book);
		return true;
	}

	@Override
	public Book getOneBook(int bookId) {
		return getSession().get(Book.class, bookId);
	}
	
	@Override
	public List<Book> getAllBooks() {
		return getSession().createQuery("from Book",Book.class).list();
	}

	@Override
	public int deleteOneBookById(int bookId) {
		Book book = getSession().get(Book.class, bookId);
		if(book != null) {
			getSession().delete(book);
			return 1;
		}
		return 0;
	}
}
