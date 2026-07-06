package in.sp.main;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class myController 
{
	//@RequestMapping("/helloPage")
	@GetMapping("helloPage")
	public ModelAndView openHelloPage() {
		
		System.out.println("Open hellopage() method excuted");
		ModelAndView mav = new ModelAndView();
		mav.setViewName("hello");
		return mav;
		
	}
	
	@GetMapping("/aboutPage")
	public ModelAndView openAboutPage() {
		
		System.out.println("openAboutPage() method excuted");
		
		ModelAndView mavs = new ModelAndView();
		mavs.setViewName("about");
		return mavs;
	}
}
