package com.cjc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.model.Student;

@Controller
public class HomeController 
{
	@RequestMapping("/")
	public String preLogin()
	{
		return "login";
	}
	
	@RequestMapping("/reg")
	public String preRegister()
	{
		return "register";
	}
	
	@RequestMapping("/log")
	public String Logged(@RequestParam("username") String un, @RequestParam("passward") String ps, Model m)
	{
		System.out.println(un+" "+ps);
		m.addAttribute("un", un);
		m.addAttribute("ps", ps);
		return "logsuccess";
	}
	
	@RequestMapping("/back")
	public String bk()
	{
		return "login";
	}
	
	@RequestMapping("/save")
	public String registered(@ModelAttribute Student stu, Model m)
	{
		m.addAttribute("s",stu);
		return "regsuccess";
	}
}
