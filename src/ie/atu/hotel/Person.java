//Base abstract for people in system.

package ie.atu.hotel;
import java.io.Serializable;

// Person is an abstract class.
public abstract class Person implements Serializable {
	protected Name name;
	protected String phoneNumber;

	// Default Constructor
	// Will be called by subclasses 
	public Person(){
		name=new Name();
		phoneNumber="";
	}
	
	// Overloaded Initialization Constructor
	public Person(Name name, String phoneNumber) {
		this.name=name;
		this.phoneNumber=phoneNumber;
	}
	
	// toString() method
	@Override  
	public String toString() {
		return name + "\t " + phoneNumber;		
	}
	
	// equals() method
	@Override  
	public boolean equals(Object obj) {
		Person pObj;
		if(obj instanceof Person)
			pObj=(Person)obj;
		else
			return false;
		
		return name.equals(pObj.name)&&
			   phoneNumber.equals(pObj.phoneNumber);		
	}

	
	// get() methods
	public Name getName() {
		return this.name;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	// set() methods
	public void setName(Name name) {
		this.name=name;
	}
	public void setPhoneNumber(String phoneNumberIn) {
		phoneNumber=phoneNumberIn;
	}

}
