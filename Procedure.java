/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This Procedure class is for storing information about the procedure and for performing operations on it.
 * Due: 09/29/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

public class Procedure { //this class is for procedure information 
	private String procedureName, date, practitionerName;
	private double procedureCharge;
	//the above fields are for procedure related information only 
	
	public Procedure () {  //no arg constructor, just setting everything to default/non meaningful values
		procedureName = "";
		date = "";
		practitionerName = "";
		procedureCharge = 0.0;
	}
	
	//constructor to initialize only procedure name and date 
	public Procedure (String passedProcedureName, String passedDate) {
		procedureName = passedProcedureName;
		date = passedDate;
	}
	
	//constructor initializing everything
	public Procedure (String passedProcedureName, String passedDate, String passedPractitionername, double charge) {
		procedureName = passedProcedureName;
		date = passedDate;
		practitionerName = passedPractitionername;
		procedureCharge = charge;
	}
	
	//the below methods are getters for all the fields of procedure
	public String getProcedureName () {
		return procedureName;
	}
	
	public String getDate () {
		return date;
	}
	
	public String getPractitionerName () {
		return practitionerName;
	}
	
	public double getProcedureCharge () {
		return procedureCharge;
	}
	
	//the below methods are setters for all the fields of procedure 
	public void setProcedureName (String passedProcedureName) {
		procedureName = passedProcedureName;
	}
	
	public void setDate (String passedDate) {
		date = passedDate;
	}
	
	public void setPractitionerName (String passedPractitionerName) {
		practitionerName = passedPractitionerName;
	}
	
	public void setProcedureCharge (double charge) {
		procedureCharge = charge;
	}
	
	//this method displays all information of the procedure 
	public String toString () {
		//the project requirements are very vague for this to string method
		//IT DID NOT SAY to return anything, but it only said to DISPLAY THE STRING
		System.out.println("\n   \tProcedure: " + procedureName);
		System.out.println("   \tProcedure Date: " + date);
		System.out.println("   \tPractitioner: " + practitionerName);
		System.out.println("   \tCharge: " + procedureCharge);
		return "";
	}
}
