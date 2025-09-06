package in.abhayit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
@ResponseBody
public class MessageController {

	@GetMapping("/welcomes")
	public String getWelcomeMsg()
	{
		String str ="Welcome to Maharashtra";
		
			
		int i =10/0;
	
		return str;
	}
	
	@GetMapping("/greetings")
	public String getgreetMsg()
	{
		String msg ="Good Mornign";

		
			String str =null;
			str.length();
			
		
		return msg;
	}
	
	
	
	@ExceptionHandler(value = ArithmeticException.class)
	public ModelAndView handleAE(ArithmeticException ae)
	{
		String  msg =ae.getMessage();
		ModelAndView mav = new ModelAndView();
	  mav.setViewName("error");
	  return mav;
	}
	
	
	
}
