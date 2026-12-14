//Name tester
package ie.atu.testers;

import java.util.ArrayList;

import ie.atu.hotel.Name;

// Tests the Name class
public class NameTester {

	public static void main(String[] args) {
		// Empty name
		Name personA = new Name();
		System.out.println(personA);

		// Fill in the details
		personA.setTitle("Mr");
		personA.setFirstName("Homer");
		personA.setSurname("Simpson");
		System.out.println(personA);

		// Second name
		Name personB = new Name("Mrs", "Marge", "Simpson");
		System.out.println(personB);

		// Compare the two
		if (personA.equals(personB))
			System.out.println(personA + " is the same as " + personB);
		else
			System.out.println(personA + " is not the same as " + personB);

		// Check for female titles
		if (personA.isFemale())
			System.out.println(personA + " is female.");
		else
			System.out.println(personA + " is not female.");

		if (personB.isFemale())
			System.out.println(personB + " is female.");
		else
			System.out.println(personB + " is not female.");

		// Store names in a list
		ArrayList<Name> names = new ArrayList<Name>();
		names.add(new Name("Mr", "Bart", "Simpson"));
		names.add(personA);
		names.add(personB);
		names.trimToSize();

		// Print the list
		for (Name tempName : names)
			System.out.println(tempName);
	}
}