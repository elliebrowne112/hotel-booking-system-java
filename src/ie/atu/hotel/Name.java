//Models a name. 

package ie.atu.hotel;

import java.io.Serializable;

public class Name implements Serializable {
	// Parts of the name
	private String title;
	private String firstName;
	private String surname;

	// Default empty name
	public Name() {
		this.title = this.firstName = this.surname = "";
	}

	// Creates a name from given values
	public Name(String t, String fN, String sN) {
		this.title = t;
		this.firstName = fN;
		this.surname = sN;
	}

	// Formats the full name
	@Override
	public String toString() {
		return title + " " + firstName + " " + surname;
	}

	// Compares all three parts
	@Override
	public boolean equals(Object obj) {
		Name nObject;
		if (obj instanceof Name)
			nObject = (Name) obj;
		else
			return false;

		return this.title.equals(nObject.title)
				&& this.firstName.equals(nObject.firstName)
				&& this.surname.equals(nObject.surname);
	}

	// Getters
	public String getTitle() {
		return title;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getSurname() {
		return surname;
	}

	// Setters
	public void setTitle(String setTitleTo) {
		title = setTitleTo;
	}

	public void setFirstName(String setFirstNameTo) {
		firstName = setFirstNameTo;
	}

	public void setSurname(String setSurnameTo) {
		surname = setSurnameTo;
	}

	// Checks for a female title
	public boolean isFemale() {
		if (title.equalsIgnoreCase("Miss")
				|| title.equalsIgnoreCase("Ms")
				|| title.equalsIgnoreCase("Mrs"))
			return true;
		else
			return false;
	}
}