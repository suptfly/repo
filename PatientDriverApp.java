/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This PatientDriverApp class is for displaying and getting the user information about patient, procedures, and the total charge.
 * Due: 09/29/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

import java.util.Scanner;
public class PatientDriverApp { //this is the driver class containing the main method, this class will get user input and display everything/run the program
	
	//the below fields are for all the information about the patient, procedures, and the student
	private static String firstName, middleName, lastName, streetAddress, emergencyContactNumber, city, state, zipCode, patientPhoneNumber, emergencyContactName, procedureName, procedureDate, practitionerName, studentName, studentID, dueDate;
	private static double charge = 0;

	//the below fields are for the patient object and 3 procedure objects 
	private static Patient patient;
	private static Procedure procedureOne, procedureTwo, procedureThree;
	//I had to make all of these fields static because main method is static and is giving me errors over using non static fields/variables

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter Patient's info: "); //asking for the patient's information
		System.out.println("First Name: " );
		firstName = input.nextLine();
		
		System.out.println("Middle Name: " );
		middleName = input.nextLine();
		
		System.out.println("Last Name: " );
		lastName = input.nextLine();
		
		System.out.println("Street Address: ");
		streetAddress = input.nextLine();
		
		System.out.println("Patient's City: " );
		city = input.nextLine();
		
		System.out.println("Patient's State: " );
		state = input.nextLine();
		
		System.out.println("Zip Code: " );
		zipCode = input.nextLine();
		
		System.out.println("Phone Number of patient: " );
		patientPhoneNumber = input.nextLine();
		
		System.out.println("Emergency Contact Name: " );
		emergencyContactName = input.nextLine();
		
		System.out.println("Emergency Contact Phone Number: " );
		emergencyContactNumber = input.nextLine();
		
		//initializing the patient object by using the 3rd constructor 
		patient = new Patient(firstName, middleName, lastName, streetAddress, city, state, zipCode, patientPhoneNumber, emergencyContactName, emergencyContactNumber);
	
		for (int i = 0; i < 3; i++) { //looping 3 times for 3 procedures to get initialized 
			//asking for each procedure's information 
			System.out.println("\nEnter Procedure " + (i+1) + " information below");
			System.out.println("Procedure Name: "); 
			procedureName = input.nextLine();
			
			System.out.println("Procedure Date: ");
			procedureDate = input.nextLine();
			
			System.out.println("Practitioner Name: ");
			practitionerName = input.nextLine();
			
			System.out.println("Charge $: ");
			charge = input.nextDouble();
			input.nextLine(); //using nextLine after any numeric input
			
			if (i == 0) { //procedure one initialization 
				procedureOne = new Procedure(); //using first constructor 
				procedureOne.setDate(procedureDate); //setting the remaining fields (all of them)
				procedureOne.setPractitionerName(practitionerName);
				procedureOne.setProcedureName(procedureName);
				procedureOne.setProcedureCharge(charge);
			}
			
			else if (i == 1) { //procedure two 
				procedureTwo = new Procedure(procedureName, procedureDate); //using second constructor 
				procedureTwo.setPractitionerName(practitionerName); //setting the last two fields 
				procedureTwo.setProcedureCharge(charge);
			}
			
			else if (i == 2) { //procedure three
				procedureThree = new Procedure(procedureName, procedureDate, practitionerName, charge); //using third constructor 
			}	
		} //end for loop 
		
		//below I am calling the display methods of this class to display patient and procedure (1,2,3) information
		displayPatient(patient);
		displayProcedure(procedureOne);
		displayProcedure(procedureTwo);
		displayProcedure(procedureThree);
		
		System.out.printf("\nTotal Charges: $%,.2f\n\n", calculateTotalCharges(procedureOne, procedureTwo, procedureThree)); //displaying the total charge and displaying it in comma separated two decimal point precision format 
		
		//student information
		System.out.println("Student Name: ");
		studentName = input.nextLine();
		
		System.out.println("MC#: ");
		studentID = input.nextLine();
		
		System.out.println("Due Date: ");
		dueDate = input.nextLine();
	
		input.close();
	}
	
	//this method is for displaying patient information (all 3 methods below are static because main is static)
	public static void displayPatient(Patient passedPatient) {
		System.out.println("\nPatient info: ");
		passedPatient.toString();
	}
	
	//this method is for displaying procedure information
	public static void displayProcedure (Procedure passedProcedure) {
		passedProcedure.toString();
	}
	
	//this method calculates the sum of the charges for all the procedures and returns it 
	public static double calculateTotalCharges (Procedure passedProcedureOne, Procedure passedProcedureTwo, Procedure passedProcedureThree) {
		double totalCharges = passedProcedureOne.getProcedureCharge() + passedProcedureTwo.getProcedureCharge() + passedProcedureThree.getProcedureCharge();
		return totalCharges;
	}
}
