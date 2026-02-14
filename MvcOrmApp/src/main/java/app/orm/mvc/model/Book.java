package app.orm.mvc.model;

import java.sql.Date;

import javax.persistence.*;


@Entity
@Table(name = "book_details")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "book_id")
	private int bookId;
	
	@Column(name = "book_name",length = 50,unique = true)
	private String bookName;
	
	@Column(name = "book_price")
	private double bookPrice;
	
	@Column(name = "no_of_copies")
	private int noOfCopies;
	
	@Column(name = "in_stock")
	private boolean inStock;
	
	@Column(name = "date_of_publication")
	private Date dateOfPublication;
	
	public Book() {
		super();
	}
	public Book(String bookName, double bookPrice, int noOfCopies, boolean inStock, Date dateOfPublication) {
		super();
		this.bookName = bookName;
		this.bookPrice = bookPrice;
		this.noOfCopies = noOfCopies;
		this.inStock = inStock;
		this.dateOfPublication = dateOfPublication;
	}
	public Book(int bookId, String bookName, double bookPrice, int noOfCopies, boolean inStock,
			Date dateOfPublication) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.bookPrice = bookPrice;
		this.noOfCopies = noOfCopies;
		this.inStock = inStock;
		this.dateOfPublication = dateOfPublication;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public double getBookPrice() {
		return bookPrice;
	}
	public void setBookPrice(double bookPrice) {
		this.bookPrice = bookPrice;
	}
	public int getNoOfCopies() {
		return noOfCopies;
	}
	public void setNoOfCopies(int noOfCopies) {
		this.noOfCopies = noOfCopies;
	}
	public boolean isInStock() {
		return inStock;
	}
	public void setInStock(boolean inStock) {
		this.inStock = inStock;
	}
	public Date getDateOfPublication() {
		return dateOfPublication;
	}
	public void setDateOfPublication(Date dateOfPublication) {
		this.dateOfPublication = dateOfPublication;
	}
	@Override
	public String toString() {
		return "\nBook [bookId=" + bookId + ", bookName=" + bookName + ", bookPrice=" + bookPrice + ", noOfCopies="
				+ noOfCopies + ", inStock=" + inStock + ", dateOfPublication=" + dateOfPublication + "]";
	}
	
	
}
