package com.pluralsight;

// InputStream → raw data from a file
// InputStreamReader → converts raw bytes → readable text
// BufferedReader → reads text efficiently line by line
// IOException → handles file-related errors
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

// Main → your program class
// main() → where Java starts running your program
public class Main {
    public static void main(String[] args) {
        // Stores the file name you want to read
        String fileName = "employees.csv";

        try {
            // Load file from resources
            // Looks for employees.csv inside your resources folder
            //Loads it as a stream of data
            //Works inside IDEs and packaged apps (like JAR files)
            InputStream inputStream =
                    Employee.class.getClassLoader().getResourceAsStream(fileName);
            // File not found check
            // If file doesn't exist → inputStream is null
            // Program prints error and stops early
            if (inputStream == null) {
                System.out.println("File not found in resources: " + fileName);
                return;
            }
            // Try-with-resources starts here
            // Wraps the stream so you can read text
            // Makes reading faster (BufferedReader)
            // Automatically closes the file when done
            try (BufferedReader reader =
                         new BufferedReader(new InputStreamReader(inputStream))) {
                // Reading line by line
                // Reads one line at a time
                // Stops when it reaches end of file (null)
                String line;
                while ((line = reader.readLine()) != null) {
                    // Convert line → Employee
                    // Sends the text line to a method
                    // That method turns it into an Employee object
                    Employee emp = parseEmployee(line);

                    if (emp != null) {
                        // Sends the text line to a method
                        // That method turns it into an Employee object
                        // If parsing failed → returns null
                        // This prevents your program from crashing

                        System.out.printf(
                                // Print employee info
                                "ID: %d | Name: %s | Gross Pay: $%.2f%n",
                                emp.getEmployeeId(),
                                emp.getName(),
                                emp.getGrossPay()
                                // %d → integer
                                // %s → string
                                // %.2f → decimal (2 decimal places)
                        );
                    }
                }
            }
            // Catch errors
            // Handles file-reading errors
            // Prevents program from crashing
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // parse one line - Employee method
    // Take one line of text
    // Convert it into an Employee object
    public static Employee parseEmployee(String line) {
        // Split the line
        // Splits text using |
        String[] tokens = line.split("\\|");

        // Validate structure
        // Ensures correct number of values
        // If not → prints error + skips line
        if (tokens.length != 4) {
            System.out.println("Invalid line format: " + line);
            return null;
        }

        try {
            // Convert text → numbers
            int id = Integer.parseInt(tokens[0]);
            String name = tokens[1];
            double hoursWorked = Double.parseDouble(tokens[2]);
            double payRate = Double.parseDouble(tokens[3]);
            // Converts strings into numbers
            // Required because file data is always text
           // Create Employee object
            // Builds a new Employee using parsed values
            return new Employee(id, name, hoursWorked, payRate);

            // Handle bad numbers
            // If text can't be converted (e.g. "abc" instead of number)
            // Prevents crash and skips bad line
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + line);
            return null;
        }
    }
}

