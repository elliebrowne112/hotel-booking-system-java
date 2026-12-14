//Models a payment card. 

package ie.atu.hotel;

public class PaymentCard {
   private long number;
   private Date expiryDate; 	// Composition
   private int securityCode;
	    
   // NO DEFAULT CONSTRUCTOR - prevents user creating a null PaymentCard

   
   public PaymentCard(long number, Date expiry, int secCode) {   
      this.number=number;
      this.expiryDate=expiry;
      this.securityCode=secCode;
   }
	
    // toString() method
    @Override
    public String toString(){
       return "Card Number:" + number;
   }
    
   // equals() method
   @Override
   public boolean equals(Object obj){
      PaymentCard pcObject;
      if (obj instanceof PaymentCard)
         pcObject = (PaymentCard)obj;
      else
         return false;
 	 
      return this.number==pcObject.number;
   }

   public long getNumber() {
      return number;
   }
   public Date getExpiryDate() {
      return expiryDate;
   }
   public int getSecurityCode() {
      return securityCode;
   }    

   // No set() methods in this class - prevents user re-setting instance variables
   
}