package in.sp.main;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import in.sp.beans.User;


@Controller
public class myController 
{
	//@RequestMapping("/helloPage")
	@GetMapping("/helloPage")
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
	
	@GetMapping("/myForm")
	public String openMyFormPage() {
		return "form";
	}
	
//	@PostMapping("/submitForm")
//	public String handleMyForm(HttpServletRequest req) {
//		String myname = req.getParameter("name");
//		String myemail = req.getParameter("email");
//		String myphno = req.getParameter("phoneno");
//		System.out.println("name :" + myname);
//		System.out.println("email :" + myemail);
//		System.out.println("phone :" + myphno);
//	    return "profile";
//	}
	
//	@PostMapping("/submitForm")
//	public String handleMyForm(
//			@RequestParam("name") String myname,
//			@RequestParam("email") String myemail,
//			@RequestParam("phoneno") String myphoneno,
//			Model model
//			) {
//		model.addAttribute("model_name", myname);
//		model.addAttribute("model_email", myemail);
//		model.addAttribute("model_phoneno", myphoneno);
//		return "profile";
//	}
	
//	@PostMapping("/submitForm")
//	public String handleMyForm(
//			@RequestParam("name") String myname,
//			@RequestParam("email") String myemail,
//			@RequestParam("phoneno") String myphoneno,
//			Model model
//			) {
//	User user = new User();
//	user.setName(myname);
//	user.setEmail(myemail);
//	user.setPhoneno(myphoneno);
//	
//	model.addAttribute("model_user", user);
//		return "profile";
//	}
	
	
	
	@PostMapping("/submitForm")
	public String handleMyForm(@ModelAttribute User user ) {
		return "profile";
	}
	

}
