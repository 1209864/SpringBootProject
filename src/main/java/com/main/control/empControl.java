package com.main.control;

import java.net.http.HttpRequest;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RestController;
import com.main.entity.emp;
import com.main.repo.LoginReop;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




//@RestController
@Controller
public class empControl {

	@Autowired
	LoginReop lp;
	
//	@GetMapping("/select")
//	public List<emp> getMethodName( ) {
//		return lp.findAll();
//	}
//	
//	@PostMapping("/insert")
//	public emp postMethodName(@RequestBody emp e) {
//		return lp.save(e);
//	}
	
//	@PutMapping("/update/{id}")
//	public emp putMethodName(@PathVariable int id, @RequestBody emp e) {
//	 e = lp.findById(id).orElse(null);
//	 if(e!=null) {
//		 return lp.save(e);
//	 }else {
//		return null;
//	 }
//	}
	
//	@PutMapping("/update")
//	public emp putMethod( @RequestBody emp e)
//	{
//		
//		return lp.save(e);
//	}
//	
//	@PutMapping("/update/{id}")
//	public emp putMethodName(@PathVariable int id, @RequestBody emp e) {
//		 e =  lp.findById(id).orElse(null);
//		 if (e!=null) {
//			return lp.save(e);
//		} else {
//           return null;
//		}
//	}
	
	@RequestMapping("/")
	public String name() {
	    return "home"; 
	}
	
	@PostMapping("/home")
	public String save(Model model,  emp e) {
	    emp val = lp.save(e);
	    if (val != null) {
	    	model.addAttribute(val);
	        model.addAttribute("success", "user register");
	    } else {
	        model.addAttribute("error", "sorry");
	    }
	    return "home";
	}
	@RequestMapping("/relogin")
	public String loginn () {
		return "login";
	}
	
	@PostMapping("/login")
	public String loginnn( String username, String password,Model model) {
	  emp user=lp.findByUsername(username);
	  if(user!=null && user.getPassword().equals(password)) {
		  model.addAttribute("name",user.getName());
		  model.addAttribute("success", "user login successfully");
			return "wellcome";
	  }else {
		  model.addAttribute("error", "username or password is wrong");
		  return "login";
	  }
	}
	@RequestMapping("/logout")
	 public String logout(HttpServletRequest r) {
		HttpSession s =r.getSession(false);
		if(s!=null) {
			s.invalidate();
		}
		return "logout";
	}
	
	@RequestMapping("/login1")
	public String logoutlogin() {
		return "login";
	}

}


