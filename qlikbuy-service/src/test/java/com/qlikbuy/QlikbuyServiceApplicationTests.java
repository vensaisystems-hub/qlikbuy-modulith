package com.qlikbuy;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;

@SpringBootTest
class QlikbuyServiceApplicationTests {

	@Test
	void contextLoads() {
	}
	
	@Test
	void verifyModules() {
		
		ApplicationModules.of(QlikbuyServiceApplication.class)
			.verify();
		
	}

}
