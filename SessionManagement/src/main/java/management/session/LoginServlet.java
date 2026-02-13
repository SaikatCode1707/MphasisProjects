package management.session;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		if(username.equals("saikat") && password.equals("123")) {
			
			
			HttpSession httpSession = request.getSession();
			System.out.println(httpSession.getId());
			
			httpSession.setAttribute("username", username);
			
			
			
			response.sendRedirect("welcome.jsp");
		}else {
			response.sendRedirect("login.jsp?message=Invalid Credentials");
		}
	}

}
