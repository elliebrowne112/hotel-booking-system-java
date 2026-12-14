package ie.atu.hotel;

import java.io.Serializable;


 // Models a date (day, month, year).
 
public class Date implements Serializable {
	private int day;
	private int month;
	private int year;

	// Default date: 1/1/1900
	public Date() {
		day = 1;
		month = 1;
		year = 1900;
	}

	// Creates a date from given values
	public Date(int day, int month, int year) throws IllegalArgumentException {
		// Check values are in range
		if (day < 1 || day > 31 || month < 1 || month > 12 || year < 1900)
			throw new IllegalArgumentException("Invalid Date.");

		this.day = day;
		this.month = month;
		this.year = year;
	}

	// Formats as d/m/y
	@Override
	public String toString() {
		return (day + "/" + month + "/" + year);
	}

	// Compares two dates
	@Override
	public boolean equals(Object obj) {
		Date dObject;
		if (obj instanceof Date)
			dObject = (Date) obj;
		else
			return false;

		return (this.day == dObject.day
				&& this.month == dObject.month
				&& this.year == dObject.year);
	}

	// Getters
	public int getDay() {
		return day;
	}

	public int getMonth() {
		return month;
	}

	public int getYear() {
		return year;
	}

	// Setters with range checks
	public void setDay(int setDayTo) throws IllegalArgumentException {
		if (setDayTo < 1 || setDayTo > 31)
			throw new IllegalArgumentException("Invalid Day.");

		day = setDayTo;
	}

	public void setMonth(int setMonthTo) throws IllegalArgumentException {
		if (setMonthTo < 1 || setMonthTo > 12)
			throw new IllegalArgumentException("Invalid Month.");

		month = setMonthTo;
	}

	public void setYear(int setYearTo) throws IllegalArgumentException {
		if (setYearTo < 1900)
			throw new IllegalArgumentException("Invalid Year.");

		year = setYearTo;
	}
}