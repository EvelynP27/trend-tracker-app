package com.evelyn.trendtracker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Verifies that the Spring Boot application context loads successfully.
 *
 * Ensures that application configuration, dependency injection,
 * and database connectivity are correctly initialized.
 */
@SpringBootTest
@ActiveProfiles("test")
class TrendTrackerApplicationTests {

	@Test
	void contextLoads() {
	}

}