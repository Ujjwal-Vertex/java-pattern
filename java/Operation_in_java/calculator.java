import java.util.*;
public class calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter button number (1-4):");
        System.out.println("select 1 to add two numbers:");
        System.out.println("select 2 to subtract two numbers:");
        System.out.println("select 3 to multiply two numbers:");
        System.out.println("select 4 to divide two numbers:");

        System.out.println("Enter first numbers:");
        int a = scanner.nextInt();
        System.out.println("Enter second numbers:");
        int b = scanner.nextInt();
        System.out.println("Enter your choice 1/2/3/4:");
        switch(scanner.nextInt()) {
            case 1 -> {
                System.out.println("You pressed button 1 add.");
                System.out.println("Sum: " + (a + b));
            }
            case 2 -> {
                System.out.println("You pressed button 2 subtract.");
                System.out.println("Difference: " + (a - b));
            }
            case 3 -> {
                System.out.println("You pressed button 3 multiply.");
                System.out.println("Product: " + (a * b));
            }
            case 4 -> {
                System.out.println("You pressed button 4 divide.");
                System.out.println("Quotient: " + (a / b));
            }
            default -> System.out.println("Invalid button pressed.");
        }

    }
}