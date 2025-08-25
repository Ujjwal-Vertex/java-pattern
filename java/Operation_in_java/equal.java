import java.util.*;
public class equal{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        if( a == b) {
            System.out.println("The numbers are equal.");
        } else if(a > b) {
            System.out.println("The a is greater than b.");
        } else {
            System.out.println("The b is greater than a.");
        }
    }
}