//Guest tester
package ie.atu.testers;

import java.util.ArrayList;

import ie.atu.hotel.Date;
import ie.atu.hotel.Guest;
import ie.atu.hotel.Name;
import ie.atu.hotel.PaymentCard;

public class GuestTester {

	public static void main(String[] args) {
		// List of guests
		ArrayList<Guest> guests = new ArrayList<Guest>();

		// First guest
		Name name = new Name("Mr", "Homer", "Simpson");
		PaymentCard card = new PaymentCard(1111222233334444L,
				new Date(31, 12, 2027), 111);
		Guest guest = new Guest(name, "087 1234567",
				"homer.simpson@atu.ie", card);
		guests.add(guest);

		// Second guest
		name = new Name("Mrs", "Marge", "Simpson");
		card = new PaymentCard(5555666677778888L,
				new Date(31, 12, 2026), 222);
		guest = new Guest(name, "086 1234567",
				"marge.simpson@atu.ie", card);
		guests.add(guest);

		// Third guest
		name = new Name("Miss", "Lisa", "Simpson");
		card = new PaymentCard(9999888877776666L,
				new Date(31, 3, 2025), 333);
		guest = new Guest(name, "087 9876543",
				"lisa.simpson@atu.ie", card);
		guests.add(guest);

		// Print all guests
		System.out.println("LIST OF GUESTS");
		for (Guest g : guests)
			System.out.println(g);

		// Count males and females by title
		int maleCount = 0, femaleCount = 0;
		for (Guest g : guests)
			if (g.getName().isFemale())
				femaleCount++;
			else
				maleCount++;

		System.out.println("\nMALE/FEMALE GUEST COUNT");
		System.out.println(maleCount + " MALE(S), " + femaleCount + " FEMALE(S).");

		// Print each guest's card details
		System.out.println("\nGUEST CREDIT CARD DETAILS");
		for (Guest g : guests)
			System.out.println(g.getName() + " " + g.getPaymentCard());
	}
}