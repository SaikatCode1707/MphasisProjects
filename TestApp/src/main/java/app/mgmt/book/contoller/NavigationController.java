package app.mgmt.book.contoller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NavigationController {

	@GetMapping("/")
	public String openPage() {
		System.out.println("Hi");
		return "index";
	}
}
