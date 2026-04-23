package com.pluralsight;

// Class definition
// Creates a blueprint for an Employee
// Template for creating employee objects
public class Employee {

    // Attributes
    // employeeId → unique ID
    // name → employee’s name
    // hoursWorked → hours worked
    // payRate → hourly pay
    private final int employeeId; // immutable
    private String name;
    private double hoursWorked;
    private double payRate;

    // Constructor
    // Sets the ID directly
    public Employee(int employeeId, String name, double hoursWorked, double payRate) {
        this.employeeId = employeeId;
        // Setter = validation
        // This avoids:
        // Empty name
        // Negative hours
        // Negative pay
        setName(name);
        setHoursWorked(hoursWorked);
        setPayRate(payRate);
    }
    // Getters
    // fields are private → you can't access them directly
    public int getEmployeeId() {
        return employeeId;
    }
    // Setters
    public String getName() {
        return name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    // Setters with validation
    // Checks if:
    // Name is null
    // Or empty (even spaces)
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            // If invalid
            System.out.println("Name cannot be empty.");
        } else {
            // If valid
            this.name = name;
        }
    }
    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked < 0) {
            System.out.println("Hours worked cannot be negative.");
        } else {
            this.hoursWorked = hoursWorked;
        }
    }
    public void setPayRate(double payRate) {
        if (payRate < 0) {
            System.out.println("Pay rate cannot be negative.");
        } else {
            this.payRate = payRate;
        }
    }
    // Business method
    public double getGrossPay() {
        return hoursWorked * payRate;
    }
}

