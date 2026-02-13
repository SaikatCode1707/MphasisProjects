package demo.jsp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/coreJstlDemo")
public class Ex05CoreJstlDemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Student s1 = new Student("Saikat", 8509904168L, LocalDate.of(2025, 11, 10),new String[]{"Physics","Math","Biology"});
		Student s2 = new Student("Souvik", 8617035732L, LocalDate.of(2026, 1, 10),new String[]{"Physics","Math"});
		Student s3 = new Student("Abishek", 8509234168L, LocalDate.of(2025, 6, 22),new String[]{"Physics","Computer Application","Biology"});
		Student s4 = new Student("Anway", 8509454168L, LocalDate.of(2025, 8, 2),new String[]{"Chemistry","Biology"});
		Student s5 = new Student("Surya", 9109904168L, LocalDate.of(2025, 9, 1),new String[]{"Social","Math","Geography"});
		Student s6 = new Student("Dadu", 8509906768L, LocalDate.of(2025, 5, 5),new String[]{"Physics","Math","Biology","Chemistry"});
		Student s7 = new Student("Sayan", 8509901268L, LocalDate.of(2025, 3, 12),new String[]{"Physics","Biology","Computer Science"});
		
		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		students.add(s5);
		students.add(s6);
		students.add(s7);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("ex05_core_tags_jstl.jsp");
		request.setAttribute("studentDetails", students);
		dispatcher.forward(request, response);
	}
}
