package com.cdac.namedisplay;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NameController {
	
	@GetMapping("/")
	public String showForm()
	{
		return "index";
	}
	
	@PostMapping("/display")
	public String displayName(
			@RequestParam("username") 
			String name,
			Model model)
	{
		model.addAttribute("msg", "Welcome to Spring Boot, "+ name);
		return "result";
	}
}
