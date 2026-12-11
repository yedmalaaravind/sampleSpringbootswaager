package com.example.firstdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SampleSpringBootAppApplicationTests {

	@Autowired
	private Controller controller;

	@Test
	public void contextLoads() {
		assertNotNull(controller);
	}

	@Test
	public void getReturnsPatientDataForKnownPatient() {
		assertEquals("data found for id Prashanth=123"
				+ "age=123, id=234,name=madhu,adresss= 55 madison, drug=parascematl ",
				controller.get(123));
	}

	@Test
	public void getReturnsNotFoundForUnknownPatient() {
		assertEquals("data not found for id 456", controller.get(456));
	}

	@Test
	public void getReturnsNotFoundForZeroPatientId() {
		assertEquals("data not found for id 0", controller.get(0));
	}

	@Test
	public void patientDataReturnsExpectedDetails() {
		assertEquals("age=123, id=234,name=madhu,adresss= 55 madison, drug=parascematl ",
				controller.patientData());
	}

}
