package ie.atu.testers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import ie.atu.hotel.Date;

public class DateTest {
	private Date d1;

	// Runs before every test
	@Before
	public void setUp() {
		d1 = new Date();
	}

	// Default constructor
	@Test
	public void testDate() {
		assertEquals("Day should be 1", 1, d1.getDay());
		assertEquals("Month should be 1", 1, d1.getMonth());
		assertEquals("Year should be 1900", 1900, d1.getYear());
	}

	// Valid values
	@Test
	public void testDateIntIntInt() {
		d1 = new Date(5, 6, 2020);
		assertEquals(5, d1.getDay());
		assertEquals(6, d1.getMonth());
		assertEquals(2020, d1.getYear());
	}

	// Invalid values
	@Test(expected = IllegalArgumentException.class)
	public void testDateIntIntIntForException() {
		d1 = new Date(33, 12, 2020);
	}

	@Test
	public void testToString() {
		assertEquals("1/1/1900", d1.toString());
	}

	@Test
	public void testSetDay() {
		d1.setDay(15);
		assertEquals(15, d1.getDay());
	}

	@Test
	public void testSetMonth() {
		d1.setMonth(9);
		assertEquals(9, d1.getMonth());
	}

	@Test
	public void testSetYear() {
		d1.setYear(2010);
		assertTrue("Year should be 2010", d1.getYear() == 2010);
	}

	// Setters reject invalid values
	@Test(expected = IllegalArgumentException.class)
	public void testSetDayForException() {
		d1.setDay(32);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testSetMonthForException() {
		d1.setMonth(13);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testSetYearForException() {
		d1.setYear(1899);
	}
}