 //Models a hotel guest.

package ie.atu.hotel;


public class Guest extends Person {
	// Extra guest details
	private String emailAddress;
	private PaymentCard paymentCard;

	// Default guest
	public Guest() {
		super();
		emailAddress = "";
	}

	// Creates a guest from given values
	public Guest(Name name, String phoneNumber, String emailAddress, PaymentCard paymentCard) {
		// Person sets name and phone number
		super(name, phoneNumber);
		this.emailAddress = emailAddress;
		this.paymentCard = paymentCard;
	}

	// Person details plus email
	@Override
	public String toString() {
		return super.toString() + "\t " + emailAddress + ".";
	}

	// Email getter and setter
	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	// Payment card getter and setter
	public PaymentCard getPaymentCard() {
		return paymentCard;
	}

	public void setPaymentCard(PaymentCard paymentCard) {
		this.paymentCard = paymentCard;
	}
}