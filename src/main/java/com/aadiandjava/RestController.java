package com.aadiandjava;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	@GetMapping("/welcome")
	public String getWelcome()
	{
		return "Welcome Everyone";
	}
	
	@GetMapping("/names")
	public String[] getNames()
	{
		return new String[] {"Aadi","Ram","Shyam"};
	}
}
