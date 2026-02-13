package demo.jsp;

import jakarta.servlet.AsyncContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Random;


@WebServlet(value="/temprature",asyncSupported = true)
public class TemparatureServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AsyncContext context = request.startAsync();
		context.start(()->{
			try {
				
				Thread.sleep(2000);
				int temp = 20+new Random().nextInt(10);
				context
					.getResponse()
					.getWriter()
					.write(String.valueOf(temp));
				
			} catch (Exception e) {
				e.printStackTrace();
			}finally {
				context.complete();
			}
		});
	}

}
