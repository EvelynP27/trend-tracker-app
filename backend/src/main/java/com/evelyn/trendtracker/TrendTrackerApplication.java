package com.evelyn.trendtracker;

import com.evelyn.trendtracker.config.AnomalyProperties;
import com.evelyn.trendtracker.config.HuggingFaceProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main entry point for the Trend Tracker Spring Boot application.
 *
 * Starts the Spring application context and initializes all
 * components required for article ingestion, trend analysis,
 * and API services.
 */
@EnableConfigurationProperties({
		HuggingFaceProperties.class,
		AnomalyProperties.class
})
@EnableScheduling
@SpringBootApplication
public class TrendTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				TrendTrackerApplication.class,
				args
		);
	}
}