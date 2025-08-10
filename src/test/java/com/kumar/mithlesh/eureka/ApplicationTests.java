package com.kumar.mithlesh.eureka;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.DEFINED_PORT;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = DEFINED_PORT, properties = {"spring.profiles.active=test"})
public class ApplicationTests {
	@Autowired
	private TestRestTemplate testRestTemplate;

	@Test
	public void catalogLoads() {
		ResponseEntity<String> entity = testRestTemplate.getForEntity("/eureka/apps", String.class);
		System.out.println("/eureka/apps status: " + entity.getStatusCode());
		System.out.println("/eureka/apps content-type: " + entity.getHeaders().getContentType());
		System.out.println("/eureka/apps body: " + entity.getBody());
		assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
	}

	@Test
	public void adminLoads() {
		ResponseEntity<String> entity = testRestTemplate.getForEntity("/actuator/env", String.class);
		System.out.println("/actuator/env status: " + entity.getStatusCode());
		System.out.println("/actuator/env content-type: " + entity.getHeaders().getContentType());
		System.out.println("/actuator/env body: " + entity.getBody());
		assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
	}
}
