package kh.edu.cstad.program.homework;

import java.util.Scanner;

public class Helper {

    public static double payment(String label) {
        Scanner input = new Scanner(System.in);

        double monthlySalary = 0;
        double overtimeHours = 0;

        // ===== Get Monthly Salary =====
        do {
            try {
                System.out.print(label + " (Monthly salary): ");
                monthlySalary = Double.parseDouble(input.nextLine());

                if (monthlySalary <= 0) {
                    System.out.println("Error: Salary must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values.");
                monthlySalary = 0; // force retry
            }
        } while (monthlySalary <= 0);

        // ===== Get Overtime Hours =====
        do {
            try {
                System.out.print("Enter overtime hours (monthly): ");
                overtimeHours = Double.parseDouble(input.nextLine());

                if (overtimeHours < 0) {
                    System.out.println("Error: Overtime hours cannot be negative.");
                    overtimeHours = -1;
                } else if (overtimeHours > 240) { // 60 hours/week × 4 weeks
                    System.out.println("Error: Maximum overtime is 240 hours per month (60 per week).");
                    overtimeHours = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values.");
                overtimeHours = -1;
            }
        } while (overtimeHours < 0);

        // ===== Calculation =====
        double hourlyRate = monthlySalary / 160.0; // 160 hrs per month
        double overtimePay = overtimeHours * hourlyRate * 1.5;
        double totalSalary = monthlySalary + overtimePay;

        System.out.println("Base Salary: $" + monthlySalary);
        System.out.println("Overtime Hours: " + overtimeHours);
        System.out.println("Overtime Pay: $" + overtimePay);
        System.out.println("Total Salary: $" + totalSalary);

        return totalSalary;
    }
}
