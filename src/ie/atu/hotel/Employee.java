//Models Employee
package ie.atu.hotel;

import java.io.Serializable;
import java.text.DecimalFormat;

import javax.swing.JOptionPane;

// Models an employee
public class Employee extends Person implements Payable, Serializable {
	// Employee details
	private Date dob;
	private Date startDate;
	private double salary;
	private int number;

	// Used to give each employee a unique number
	private static int nextNumber = 10000;

	private final double MAX_SALARY = 150000;

	// Default employee
	public Employee() {
		super();
		dob = new Date();
		startDate = new Date();
		salary = 0.0;
		number = nextNumber++;
	}

	// Creates an employee from given values
	public Employee(Name name, String phoneNo, Date dob, Date startDate, double salary) {
		super(name, phoneNo);
		this.dob = dob;
		this.startDate = startDate;
		this.salary = salary;
		number = nextNumber++;
	}

	// Formats number, name and salary
	@Override
	public String toString() {
		DecimalFormat df = new DecimalFormat("#.00");
		return number + " " + name + " \u20AC" + df.format(salary) + ".";
	}

	// Compares employees by number
	@Override
	public boolean equals(Object obj) {
		Employee eObject;
		if (obj instanceof Employee)
			eObject = (Employee) obj;
		else
			return false;

		return (this.number == eObject.number);
	}

	// Getters and setters
	public void setDOB(Date dob) {
		this.dob = dob;
	}

	public Date getDOB() {
		return dob;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public int getNumber() {
		return number;
	}

	// Reads details; returns false if cancelled or invalid
	public boolean read() {
		String[] labels = {"Title", "First Name", "Surname", "Phone Number",
				"DOB Day", "DOB Month", "DOB Year",
				"Start Date Day", "Start Date Month", "Start Date Year", "Salary"};
		String[] in = new String[labels.length];

		// Stop if Cancel is clicked
		for (int i = 0; i < labels.length; i++) {
			in[i] = JOptionPane.showInputDialog("Enter " + labels[i] + ":");
			if (in[i] == null)
				return false;
		}

		try {
			// Check numbers and dates before changing anything
			Date newDob = new Date(Integer.parseInt(in[4].trim()),
					Integer.parseInt(in[5].trim()), Integer.parseInt(in[6].trim()));
			Date newStart = new Date(Integer.parseInt(in[7].trim()),
					Integer.parseInt(in[8].trim()), Integer.parseInt(in[9].trim()));
			double newSalary = Double.parseDouble(in[10].trim());

			name = new Name(in[0], in[1], in[2]);
			phoneNumber = in[3];
			dob = newDob;
			startDate = newStart;
			salary = newSalary;
			return true;
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(null, "Invalid number or date. Nothing was changed.");
			return false;
		}
	}

	// Avoids reusing numbers after loading
	public static void reserveNumber(int used) {
		if (used >= nextNumber)
			nextNumber = used + 1;
	}

	// Monthly pay after tax
	@Override
	public double calculatePay(double taxPercentage) {
		double pay = salary / 12;
		pay -= (pay * (taxPercentage / 100));
		return pay;
	}

	// Raises salary, capped at the maximum
	@Override
	public double incrementSalary(double incrementAmount) {
		salary += incrementAmount;

		if (salary > MAX_SALARY)
			salary = MAX_SALARY;

		return salary;
	}
	
	
	public double calculateBonus() {
		if (salary < 50000)
			return salary * 0.05;
		return salary * 0.02;
	}
}
