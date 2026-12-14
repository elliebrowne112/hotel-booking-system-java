package ie.atu.testers;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ie.atu.hotel.Date;
import ie.atu.hotel.Employee;
import ie.atu.hotel.Name;

public class EmployeeTest {

	// Builds an employee with the given salary
	private Employee employeeWithSalary(double salary) {
		return new Employee(new Name("Ms", "Lisa", "Simpson"), "086 0987653",
				new Date(20, 12, 1992), new Date(1, 1, 2020), salary);
	}

	// Below 50,000 gets 5%
	@Test
	public void testCalculateBonusBelow50000() {
		assertEquals(2200.00, employeeWithSalary(44000).calculateBonus(), 0.001);
	}

	// Above 50,000 gets 2%
	@Test
	public void testCalculateBonusAbove50000() {
		assertEquals(1200.00, employeeWithSalary(60000).calculateBonus(), 0.001);
	}

	// Exactly 50,000 gets 2%
	@Test
	public void testCalculateBonusAt50000() {
		assertEquals(1000.00, employeeWithSalary(50000).calculateBonus(), 0.001);
	}
}