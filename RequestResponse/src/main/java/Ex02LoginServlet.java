

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class Ex02LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("username");
		String password = request.getParameter("password");
		
		System.out.println("Here in login servlet");
		
		if(userName.equals("Saikat Bera") && password.equals("1234")) {
			response.sendRedirect("ex04_login_success.html");
		}else {
			response.sendRedirect("ex03_login_fail.html");
		}
	}

}
