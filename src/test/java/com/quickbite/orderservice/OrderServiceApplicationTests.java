package com.quickbite.orderservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
class OrderServiceApplicationTests {

	@Autowired
	private DataSource dataSource;

	@Test
	void contextLoadsAndConnectsToPostgres() throws Exception {
		assertNotNull(dataSource);
		try (Connection connection = dataSource.getConnection()) {
			assertFalse(connection.isClosed());
		}
	}

}
