package edu.iastate.cs228.hw1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CasualTest {
	private static Casual c;
	private static Town town;
	private static Reseller r;
	@BeforeAll
	static void setUp1() throws Exception {
		town = new Town(1,1);
		c = new Casual(town,0,0);
		r = new Reseller(town, 0,1);
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		c = null;
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testWho() {
		State test = State.CASUAL;
		assertEquals(test, c.who());
	}

	@Test
	void testNext() {
		State test = State.RESELLER;
		c.next(town);
		assertEquals(test, c.who());
	}

	@Test
	void testCasual() {
		fail("Not yet implemented");
	}

}
