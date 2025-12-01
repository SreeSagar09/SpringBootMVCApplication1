package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping(path = "/app")
public class AppController {
	
	@GetMapping(path = "/homePage")
	public String getHomePage() {
		
		String pageName = null;
		try {
			pageName = "home";
		} catch (Exception e) {
			e.printStackTrace();
			pageName = "error";
		}
		return pageName;
	}
	
	@GetMapping(path = "/page1")
	public String getPage1() {
		
		String pageName = null;
		try {
			pageName = "page1";
		} catch (Exception e) {
			e.printStackTrace();
			pageName = "error";
		}
		return pageName;
	}
	
	@GetMapping(path = "/page2")
	public String getPage2() {
		
		String pageName = null;
		try {
			pageName = "page2";
		} catch (Exception e) {
			e.printStackTrace();
			pageName = "error";
		}
		return pageName;
	}
	
	@GetMapping(path = "/page3")
	public String getPage3() {
		
		String pageName = null;
		try {
			pageName = "page3";
		} catch (Exception e) {
			e.printStackTrace();
			pageName = "error";
		}
		return pageName;
	}
	
}
