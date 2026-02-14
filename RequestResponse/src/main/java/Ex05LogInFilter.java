

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.awt.TextArea;
import java.io.IOException;
import java.lang.System.Logger;

import javax.swing.text.Highlighter.Highlight;

import org.graalvm.compiler.hotspot.amd64.AMD64HotSpotLoadConfigValueOp;

public class Ex05LogInFilter extends HttpFilter implements Filter {
	public void destroy() {
		System.out.println("destroy() method of filter is called");
	}
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest req = (HttpServletRequest)request;
		HttpServletResponse res = (HttpServletResponse) response;
		
		
		String userName = req.getParameter("username");
		String password = req.getParameter("password");
		
		if(userName == null || userName.isEmpty() || password==null || password.isEmpty()) {
			res.sendRedirect("ex03_login_fail.html");
		}else {
			System.out.println("All good, forwarding to LoginServlet");
			
			long start = System.currentTimeMillis();
			chain.doFilter(request, response);
			long complete = System.currentTimeMillis();
			
			System.out.println("Total time required = "+(complete - start));
			System.out.println("All good returning the response");
		}
		
	}
	public void init(FilterConfig fConfig) throws ServletException {
		System.out.println("init() method of filter is called");
	}

}
