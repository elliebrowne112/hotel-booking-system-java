package ie.atu.serialize;

import java.io.*;
import java.util.*;
import javax.swing.*;


import ie.atu.hotel.Employee;
import ie.atu.hotel.Name;

public class EmployeeSerializer implements Serializable {
   private ArrayList<Employee> employees;
	
   private final String FILENAME = "employees.bin";	
   private File employeesFile;	
	
   // Default Constructor
   public EmployeeSerializer(){ 
      employees = new ArrayList<Employee>();

      employeesFile=new File(FILENAME);
      
      try {
      employeesFile.createNewFile();
      }
       catch(IOException e) {
    	   System.out.println("Can't create file");
       }
      
      

   }	

   public void add(){ 
      // Create an Employee object
      Employee employee = new Employee(); 
	 
      // TODO - Update add() so it checks if Cancel was clicked when reading Employee
	     if(employee.read())   //if read returns true adds employee
	    	 employees.add(employee);
   }

	
   public void list(){
      String employeesToList=""; //empty string for list of employees

      if(!employees.isEmpty()) { //if empty 
         
         for(Employee tmpEmployee : employees) { //loop through employees
            employeesToList+=tmpEmployee; // add to list
            employeesToList+="\n";
         }
			
         
         JOptionPane.showMessageDialog(null, employeesToList, "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE); //displays list
      }
      else
         
         JOptionPane.showMessageDialog(null, "No Employees to list.", "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE);// or display no employees	
   }	
   
   public Employee view(){
	   if(employees.isEmpty()) { //if no employees have been added
	      JOptionPane.showMessageDialog(null, "No Employees to view.", "VIEW EMPLOYEE", JOptionPane.INFORMATION_MESSAGE); //display no employees found
	      return null;
	   }

	   Employee found = null; //set default to null 
	   boolean goodInput = false; //input needs to be correct format default set to fault

	   do {
	      try {
	         
	         String input = JOptionPane.showInputDialog(null, "Enter Employee Number to view:", "VIEW EMPLOYEE", JOptionPane.QUESTION_MESSAGE);

	         
	         if(input == null)
	            return null;

	         
	         int number = Integer.parseInt(input.trim());//changes from string to int
	         goodInput = true; //makes sure the input is correct format

	         
	         for(Employee tmpEmployee : employees) { //loop through list
	            if(tmpEmployee.getNumber() == number) {// if an employee matches input number
	               found = tmpEmployee; //assigns found to that employee
	               break;
	            }
	         }

	         if(found != null)
	            JOptionPane.showMessageDialog(null, found, "View Employee", JOptionPane.INFORMATION_MESSAGE); // is found
	         else
	            JOptionPane.showMessageDialog(null, "Employee " + number + " not found.", "", JOptionPane.INFORMATION_MESSAGE); //is not found
	      }
	      catch(NumberFormatException nfe) {
	         JOptionPane.showMessageDialog(null, "Invalid number, re-enter.", "View Employee", JOptionPane.ERROR_MESSAGE);
	      }
	      catch(Exception e) {
	         JOptionPane.showMessageDialog(null, "Something went wrong, re-enter.", "View Employee", JOptionPane.ERROR_MESSAGE);
	      }
	   } while(!goodInput); //if input isnt accurate doesnt run 

	   return found;
	}

   
   public void delete(){
      Employee employee = view(); //uses view method to get the number 
      if(employee != null)
    	  employees.remove(employee);
   }


   public void edit(){
	   Employee employee = view();
	   if(employee != null)
		   employee.read(); //uses read method to bring up dialog box with title name and phone number options 
   }
	
   
   public void serializeEmployees(){
	   ObjectOutputStream os = null;
	   
	   try { 
		   FileOutputStream fileStream = new FileOutputStream(employeesFile);
		   os = new ObjectOutputStream(fileStream);
		   os.writeObject(employees);
		   os.close();
	   }
	   catch(FileNotFoundException e) {
		   System.out.println("Cant open file " + employeesFile.getName());
	   }
		 
	   catch(IOException e){
		   System.out.println("Cannot write to " + employeesFile.getName() + ".");
			   }
  	 
   }

   public void deserializeEmployees(){
      ObjectInputStream is=null;

      if(employeesFile.length() != 0) {	   // if there employeesFile is not empty	
         try {
            // Deserialize the ArrayList...
            FileInputStream fileStream = new FileInputStream(employeesFile);
				
            is = new ObjectInputStream(fileStream);
						
            employees = (ArrayList<Employee>)is.readObject();
            
            for (Employee e : employees)
            Employee.reserveNumber(e.getNumber());
          
            is.close();
         }
         catch(FileNotFoundException e){
            System.out.println("Cannot open file " + employeesFile.getName() + ".");
         }
         catch(IOException e){
            System.out.println("Cannot read from " + employeesFile.getName() + ".");
         }
         catch(ClassNotFoundException e){
            System.out.println("Employee class not found during deserialization.");
         	}
      	}
   	}
}