import java.util.ArrayList;

/*********************************************************
 * Name: Lastazia Dickens
 * Date: 04/17/2026
 * Description: Class to handle the storage and display 
 * of calculation history.
 *********************************************************/

public class CalcHistory {
    private ArrayList<String> log = new ArrayList<>();

    // Saves the record to our "Bunker Archives"
    public void saveRecord(String op, ArrayList<Double> inputs, double result) {
        String record = op + " with " + inputs.toString() + " = " + result;
        log.add(record);
    }

    // Displays everything we've done so far
    public void showHistory() {
        System.out.println("\nHISTORY");
        if (log.isEmpty()) {
            System.out.println("No records found in the archives.");
        } else {
            for (String entry : log) {
                System.out.println(entry);
            }
        }
        System.out.println("");
    }
}