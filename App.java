/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/17/2026
 * Assignment: SDC230 Project Week 2 - Modular Calculator
 * Description: Main application handling user interface, 
 * menu looping, input verification, and history logging.
 *********************************************************/
import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calculator myCalc = new Calculator();
        
        // FIX 1: Ensure this matches your file name 'CalcHistory.java'
        CalcHistory myHistory = new CalcHistory(); 
        
        boolean contRunning = true;

        // 1. Informative Line (SCREENSHOT 1)
        System.out.println("Project Week 2 - Modular Calculator - Lastazia Dickens");
        System.out.println("");

        // 2. Welcome Message & Instructions (SCREENSHOT 2)
         System.out.println("WELCOME TO THE DICKENS MATH-PRO SYSTEM");
        System.out.println("Instructions: Please enter numbers when prompted.");
        System.out.println("In case of an Zombie Invasion, please remain calm.");
        System.out.println();

        while (contRunning) {
            // 3. Menu Generation
            System.out.println("MAIN MENU:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. View Calculation History");
            System.out.println("6. Exit");
            System.out.print("Please select an option: ");

            String choice = input.next();

            if (choice.equals("6")) {
                contRunning = false;
                continue;
            } else if (choice.equals("5")) {
                myHistory.showHistory();
                continue;
            }

            // Getting Additional Information
            ArrayList<Double> numList = new ArrayList<>();
            System.out.println("Enter numbers (type 'done' to finish):");
            
            while (input.hasNextDouble()) {
                numList.add(input.nextDouble());
            }
            input.next(); // Consume the "done" string

            if (numList.size() < 2) {
                System.out.println("Error: You must enter at least two numbers.");
                continue;
            }

            // User Verification Step
            System.out.println("You entered: " + numList);
            System.out.print("Is this correct? (y/n): ");
            String confirm = input.next();

            if (confirm.equalsIgnoreCase("y")) {
                double result = 0;
                String calcType = "";

                // Response to User Selection
                switch (choice) {
                    case "1":
                        result = myCalc.add(numList);
                        calcType = "Addition Result";
                        break;
                    case "2":
                        result = myCalc.subtract(numList);
                        calcType = "Subtraction Result";
                        break;
                    case "3":
                        result = myCalc.multiply(numList);
                        calcType = "Multiplication Result";
                        break;
                    case "4":
                        result = myCalc.divide(numList);
                        calcType = "Division Result";
                        break;
                    default:
                        System.out.println("Functionality not implemented yet.");
                        continue;
                }

                // Display result and save to history
                myCalc.printFormattedResult(calcType, result);
                
                // FIX 2: Changed opLabel to calcType to match the variable above
                myHistory.saveRecord(calcType, numList, result); 

            } else {
                System.out.println("Calculation cancelled by user.");
            }
            System.out.println();
        }

        // 3. Closing Message (SCREENSHOT 3)
        System.out.println("\nThank you for using the Dickens Math-Pro!");
        System.out.println("The bunker is safe. Goodbye!");
        
        input.close();
    }
}

