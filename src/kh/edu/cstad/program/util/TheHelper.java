package kh.edu.cstad.program.util;

import java.util.Scanner;

public class TheHelper {

    private static final Scanner scanner = new Scanner(System.in);

    public static double getDecimal(String label) {
        do {

            try {
                System.out.print(label + ": ");
                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println(label + "Invalid input");
            }

        } while (true);
    }
    // to enter integer number
    public static int getInteger(String label) {
        do {

            try {
                System.out.print(label + ": ");
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println(label + "Invalid input");
            }

        } while (true);
    }

    // find the max and min number 

    public static String getText (int min, int max, String label) {

        do {
                System.out.print(label + ": ");
                String text = scanner.nextLine();
               if (text.length() >= min && text.length() <= max) {
                   return text;
               } else  {
                   System.out.println(label + "text must be between " + min + " and " + max);
               }

        } while (true);
      
        
    }
    
}


