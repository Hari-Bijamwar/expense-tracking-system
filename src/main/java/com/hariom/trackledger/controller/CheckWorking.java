package com.hariom.trackledger.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckWorking {

	@GetMapping("/status")
	public String getStatus()
	{
		return "working properly";
	}
}
