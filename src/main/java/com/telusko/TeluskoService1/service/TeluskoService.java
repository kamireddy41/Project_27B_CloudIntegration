package com.telusko.TeluskoService1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeluskoService 
{
	@Autowired
	private TeluskoFeignClient feign;
	
	public String getMoreInfoAboutCourse()
	{
//		RestTemplate restTemplate=new RestTemplate();
//		ResponseEntity<String> response=restTemplate.getForEntity("http://localhost:8485/courseinfo", String.class);
//		
//		
//		String res=response.getBody();
		
		String res=feign.getCourseInfo();
		
		return "Telusko might come up with only Project course and api 1 res "+ res;
	}

}
