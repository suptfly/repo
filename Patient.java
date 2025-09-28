/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This Patient class is for storing the patient's information and also performing operations on it.
 * Due: 09/29/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

public class Patient { //patient class, this class has all the information of the patient (name, address, emergency contact)
	private String firstName, middleName, lastName, streetAddress, city, state, zipCode, patientPhoneNumber, emergencyName, emergencyPhoneNumber;
	//fields above are all of the patient's information 

	//no arg constructor, just setting everything to empty string
	public Patient () {
		firstName = "";
		middleName = "";
		lastName = "";
		streetAddress = "";
		city = "";
		state = "";
		zipCode = "";
		patientPhoneNumber = "";
		emergencyName = "";
		emergencyPhoneNumber = "";
	}
	
	//constructor to initialize patient's name (with proper values)
	public Patient (String first, String middle, String last) {
		firstName = first;
		middleName = middle;
		lastName = last;
	}
	
	//constructor below is initializing all the fields (with proper values)
	public Patient (String first, String middle, String last, String passedStreetAddress, String passedCity, String passedState, String passedZipCode, String passedPatientNumber, String passedEmergencyName, String passedEmergencyNumber) {
		firstName = first;
		middleName = middle;
		lastName = last;
		streetAddress = passedStreetAddress;
		city = passedCity;
		state = passedState;
		zipCode = passedZipCode;
		patientPhoneNumber = passedPatientNumber;
		emergencyName = passedEmergencyName;
		emergencyPhoneNumber = passedEmergencyNumber;
	}

	//the below methods are getter methods for all the fields of patient
	public String getFirstName () {
		return firstName;
	}
	
	public String getMiddleName () {
		return middleName;
	}
	
	public String getLastName () {
		return lastName;
	}
	
	public String getStreetAddress () {
		return streetAddress;
	}
	
	public String getCity () {
		return city;
	}
	
	public String getState () {
		return state;
	}
	
	public String getZipCode () {
		return zipCode;
	}
	
	public String getPatientPhoneNumber () {
		return patientPhoneNumber;
	}
	
	public String getEmergencyName () {
		return emergencyName;
	}
	
	public String getEmergencyPhoneNumber () {
		return emergencyPhoneNumber;
	}
	
	//the below methods are setters for the all the fields of patient 
	public void setFirstName (String first) {
		firstName = first;
	}
	
	public void setMiddleName (String middle) {
		middleName = middle;
	}
	
	public void setLastName (String last) {
		lastName = last;
	}
	
	public void setStreetAddress (String passedStreetAddress) {
		streetAddress = passedStreetAddress ;
	}
	
	public void setCity (String passedCity) {
		city = passedCity;
	}
	
	public void setState (String passedState) {
		state = passedState;
	}
	
	public void setZipCode (String passedZipCode) {
		zipCode = passedZipCode;
	}
	
	public void setPatientPhoneNumber (String passedPatientPhoneNumber) {
		patientPhoneNumber = passedPatientPhoneNumber;
	}
	
	public void setEmergencyName (String passedEmergencyName) {
		emergencyName = passedEmergencyName;
		
	}
	
	public void setEmergencyPhoneNumber (String passedEmergencyNumber) {
		emergencyPhoneNumber = passedEmergencyNumber;
	}
	
	//method to return the full name (string concatenation)
	public String buildFullName () {
		return firstName + " " + middleName + " " + lastName;
	}
	
	//method to return the full address
	public String buildAddress () {
		return streetAddress + " " + city + " " + state + " " + zipCode;
	}
	
	//method to return the full emergency contact
	public String buildEmergencyContact () {
		return emergencyName + " " + emergencyPhoneNumber;
	}
	
	//method to display all the patient information by using the build methods 
	public String toString() { 
		//the project requirements are very vague for this to string method
		//IT DID NOT SAY to RETURN anything, but it only said to DISPLAY THE STRING 
		System.out.println("   Name: " + buildFullName());
		System.out.println("   Address: " + buildAddress());
		System.out.println("   Emergency Contact: " + buildEmergencyContact());
		return "";
	}
}
