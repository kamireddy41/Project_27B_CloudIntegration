package com.telusko.TeluskoService1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.TeluskoService1.service.TeluskoService;

@RestController
public class TeluskoController 
{
	@Autowired
	private TeluskoService service;
	
	@GetMapping("/courseinfo")
	public String getCourseInfo()
	{
		return service.getMoreInfoAboutCourse();
	}

}
