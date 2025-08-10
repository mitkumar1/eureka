
# Eureka Server Sample (Java 21, Spring Boot 3.3.2)

This project is a Spring Boot Eureka Server using:
- Java 21
- Spring Boot 3.3.2
- Spring Security enabled
- Virtual thread-based scheduled tasks

## How to Run

1. Import into your IDE or use the command line.
2. Main class: `com.kumar.mithlesh.eureka.EurekaApplication`
3. Run with:
	- `mvn spring-boot:run` (Maven)
4. The server starts on port **8761** and serves the Eureka API from `/eureka`.

## Features

- **Spring Security**: Secures endpoints by default. Customize security as needed.
- **Virtual Thread Scheduler**: See `VirtualThreadScheduler.java` for a sample scheduled task using Java 21 virtual threads.



| Path             | Description  |
|------------------|--------------|
| /                        | Home page (HTML UI) listing service registrations          |
| /eureka/apps         | Raw registration metadata |


## Docker Container

You can build a Docker container using the provided Maven plugin. The container will be published as `springcloud/eureka`.
