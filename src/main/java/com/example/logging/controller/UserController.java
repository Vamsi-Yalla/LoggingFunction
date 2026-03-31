package com.example.logging.controller;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	Logger logger = LoggerFactory.getLogger(UserController.class);
	
	@Value("${logging.file.name}") 
	private String logfilePath;

	@PostMapping("/log/{name}")
	public String log(@PathVariable String name) {
		logger.info("testing he logging", name);
		logger.debug("debug is working");
		return "OK";
	}

	// in realtime and production we need a api to download the logs
	@GetMapping("/logs")
	public ResponseEntity<Resource> dowloadLogs() throws Exception {
		Path path = Paths.get(logfilePath);
		Resource resource = new UrlResource(path.toUri());
		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=app1.log")
				.body(resource);
	}

}
