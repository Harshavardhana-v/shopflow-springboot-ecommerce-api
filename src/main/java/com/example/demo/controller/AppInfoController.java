package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/info")
public class AppInfoController {
	
	@Value("${shopflow.name}")
	private String appName;
	
	@Value("${shopflow.version}")
	private String version;
	
	@Value("${shopflow.message}")
	private String message;
	
	@GetMapping
	public String getInfo() {
		return appName + " | " + version + " | " + message;
	}
	
}
