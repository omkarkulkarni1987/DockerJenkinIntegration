package com.kulkarni.omkar.DockerjenkinIntegration;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerController {
	
	@RequestMapping(value="/docker-jenkin")
	public String demo(){		
		return "Docker Jenkin Integration is Running....";
	}

}
