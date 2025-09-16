package com.DevopsAuto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DevopsAutoController {
	
	@GetMapping(value="getname")
	public String getname() {
		return "SURYA S";
	}
}
