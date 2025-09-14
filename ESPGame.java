/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This ESPGame class is functioning as a user guessing game/extra sensory game for colors (with 3 rounds per game)
 * Due: 09/15/25
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Izzat Ismailov
*/

import java.util.Scanner;
import java.util.Random;
import java.io.*;
public class ESPGame {
	public static void main(String[] args) throws IOException {
		PrintWriter outputFile = new PrintWriter("EspGameResults.txt"); //output file 
		Scanner userInput = new Scanner(System.in); //reading from keyboard
		Random randomColor = new Random(); //for making a random color (computer's choice)
		
		//these string variables below are not constants (if the user wants to play again, username, computer's random color etc)
		String userPlayAgain, userEnteredFile, userColorGuess, computerColor = "", username, dueDate, userDescription;
		
		final String CHOICE_ONE = "1. read and display on the screen first 16 names of colors from a file colors.txt, so the player can select one of them names of colors.";
		final String CHOICE_TWO = "2. read and display on the screen first 10 names of colors from a file colors.txt, so the player can select one of them names of colors.";
		final String CHOICE_THREE = "3. read and display on the screen first 5 names of colors from a file colors.txt, so the player can select one of them names of colors.";
		final String CHOICE_FOUR = "4. Exit Program";
		//these 4 string variable constants above are for the menu choices the user can select 
		
		//these constant string variables below are for all the colors in the file 
		final String COLOR_ONE = "black", COLOR_TWO = "white", COLOR_THREE = "gray", COLOR_FOUR = "silver", COLOR_FIVE = "maroon", 
					 COLOR_SIX = "red", COLOR_SEVEN = "purple", COLOR_EIGHT = "fuchsia", COLOR_NINE = "green", 
					 COLOR_TEN = "lime", COLOR_ELEVEN = "olive", COLOR_TWELVE = "yellow", COLOR_THIRTEEN = "navy", 
					 COLOR_FOURTEEN = "blue", COLOR_FIFTEEN = "teal", COLOR_SIXTEEN = "aqua";
		
		//these int variables are for the menu option, the total and correct colors guessed, and the color for which the computer randomly picked
		int userOption = 0, totalColorsGuessed = 0, correctColorsGuessed = 0, computerColorNumber = 0;
		
		final int MAX_ROUNDS = 3, MIN_OPTION = 1, MAX_OPTION = 4; //constant int for the max rounds in a game, min option and max option
	
		System.out.println("CMSC 203 Assignment 1: Test your ESP skills!");
		System.out.println("Welcome to ESP - extrasensory perception!");
		
		do {
			System.out.println();
			System.out.println("Would you please choose one of the 4 options from the menu: ");
			System.out.println(CHOICE_ONE); //display the choices menu
			System.out.println(CHOICE_TWO);
			System.out.println(CHOICE_THREE);
			System.out.println(CHOICE_FOUR);
			System.out.println();
			
			System.out.println("Enter your option: "); //1-4, which option the user wants 
			userOption = userInput.nextInt();
			
			while (userOption < MIN_OPTION || userOption > MAX_OPTION) { //input validation loop for user option
				System.out.println("Please enter a valid option 1-4: ");
				userOption = userInput.nextInt(); //re-prompting
			}
			
			userInput.nextLine(); //using after nextInt, get rid of the leftover newline 
			
			if (userOption == 4) { //I am putting this here solely if the user wants to exit immediately (not entering the filename or anything)
				break; //exit the loop/stop the game
			}

			System.out.println("Enter the filename: "); //the user is entering the file name (which should be colors.txt/their directory) to read from
			userEnteredFile = userInput.nextLine();

			File colors = new File(userEnteredFile); //new file named colors.txt
			
			if (!colors.exists()) { //checking if we can even read from colors.txt on the user's system (if it's viewable to the program)
				System.out.println("That file does not exist on your system/current directory, please move it or rename the file path");
				break; //the file isn't detectable, so exit game
			}
			
			Scanner inputFile = new Scanner(colors); //reading from colors.txt only if it exists
			System.out.println();
			
			if (userOption == 1) { //displaying the colors in the file based on the user option
				//this displays 16 colors
				System.out.println("There are 16 colors from this file (all shown): ");
				for (int i = 0; i < 16; i++) {
					System.out.println(i+1 + " " + inputFile.nextLine());
				}
				
			}
			
			else if (userOption == 2) { //display 10 colors
				System.out.println("There are 16 colors from this file (10 shown): ");
				for (int i = 0; i < 10; i++) {
					System.out.println(i+1 + " " + inputFile.nextLine());
				}
			}
			
			else if (userOption == 3) { //display 5 colors
				System.out.println("There are 16 colors from this file (5 shown): ");
				for (int i = 0; i < 5; i++) {
					System.out.println(i+1 + " " + inputFile.nextLine());
				}
			}
			
			inputFile.close(); //closing the input file/colors.txt (also resetting the read position in the process to the start of the file for the next iterations)
						
			for (int round = 1; round <= MAX_ROUNDS; round++) { //looping 3 times (3 rounds)
				System.out.println();
				System.out.println("Round " + round);
				System.out.println("I am thinking about a color. LOADING");
				System.out.println("Is it from the list above?");
				System.out.println("Enter your guess: ");
				
				userColorGuess = userInput.nextLine(); //the user guesses the color
				computerColorNumber = randomColor.nextInt(16) + 1; //generating a random color from 1-16 for the computer guess
				
				switch (computerColorNumber) { //based on the computer's random color number, determine the corresponding color
				case 1:
					computerColor = COLOR_ONE; //for case 1, the computer color should equal COLOR_ONE (random number 1 corresponds to this)
					break;
				
				case 2: //repeat case 1 for case 2, etc
					computerColor = COLOR_TWO;
					break;
					
				case 3:
					computerColor = COLOR_THREE;
					break;
					
				case 4:
					computerColor = COLOR_FOUR;
					break;
					
				case 5:
					computerColor = COLOR_FIVE;
					break;
					
				case 6:
					computerColor = COLOR_SIX;
					break;
					
				case 7:
					computerColor = COLOR_SEVEN;
					break;
					
				case 8:
					computerColor = COLOR_EIGHT;
					break;
					
				case 9:
					computerColor = COLOR_NINE;
					break;
					
				case 10:
					computerColor = COLOR_TEN;
					break;
					
				case 11:
					computerColor = COLOR_ELEVEN;
					break;
					
				case 12:
					computerColor = COLOR_TWELVE;
					break;
					
				case 13:
					computerColor = COLOR_THIRTEEN;
					break;
					
				case 14:
					computerColor = COLOR_FOURTEEN;
					break;
				
				case 15:
					computerColor = COLOR_FIFTEEN;
					break;
					
				case 16:
					computerColor = COLOR_SIXTEEN;
					break;	
					
				//no default needed since the random number generation only does 1-16
				}	
				
				System.out.println("\nI was thinking of: " + computerColor); //computer's color
				System.out.println("Round Over");
				totalColorsGuessed += 1; //the user has guessed a color (regardless of correctness)
				
				if (userColorGuess.equalsIgnoreCase(computerColor)) { //if the user's color guess equals the computer's color guess (not case sensitive)
					correctColorsGuessed += 1; //the user guessed the color correctly 
				}
			}
			
			//outside of 3 rounds loop
			System.out.println("Game Over"); //the 3 rounds ended (one game)
			System.out.println();
			System.out.println("You guessed " + correctColorsGuessed + " out of " + totalColorsGuessed + " colors correctly (across all games so far.)"); //displaying the statistics 
			
			System.out.println("Do you wish to play again? (Yes/No): "); 
			userPlayAgain = userInput.nextLine(); 
		} while (userPlayAgain.equalsIgnoreCase("yes")); //case-insensitive check that repeats the while loop as long as the user wishes to play more games (each 3 rounds)
		
		System.out.println("Game Over");
		System.out.println("Enter your name: "); //getting the user's information
		username = userInput.nextLine();
		System.out.println("Describe yourself: ");
		userDescription = userInput.nextLine();
		System.out.println("Due Date: MM/DD/YY");
		dueDate = userInput.nextLine();
		System.out.println("Username: " + username);
		System.out.println("User Description: " + userDescription);
		System.out.println("Date: " + dueDate);
		userInput.close(); //closing the scanner reading from keyboard
	
		//writing user data to the ESPGameResults.txt file 
		outputFile.println("Game Over");
		outputFile.println("You guessed " + correctColorsGuessed + " out of " + totalColorsGuessed + " colors correctly.");
		outputFile.println("Due Date: " + dueDate);
		outputFile.println("Username: " + username);
		outputFile.println("User Description: " + userDescription);
		outputFile.println("Date: " + dueDate);
		outputFile.close(); //close output file
	}
}