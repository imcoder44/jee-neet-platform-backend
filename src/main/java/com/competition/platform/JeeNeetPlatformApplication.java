package com.competition.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan({"com.competition.platform.user.entity", "com.competition.platform.content.entity", "com.competition.platform.submission.entity"})
public class JeeNeetPlatformApplication {

	public static void main(String[] args) {
		
        SpringApplication.run(JeeNeetPlatformApplication.class, args);
	}

}
