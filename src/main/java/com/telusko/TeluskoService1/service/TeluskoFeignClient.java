package com.telusko.TeluskoService1.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="TELUSKOSERVICE1")
public interface TeluskoFeignClient
{
	@GetMapping("/courseinfo")
	public String getCourseInfo();

}
