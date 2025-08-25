import java.util.*;
public class Age {
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = scanner.nextInt();
        System.out.println("Enter your name:");
        String name = scanner.next();
        if(age > 18) {
            System.out.println(name + ", you are an adult.");
        } else {
            System.out.println(name + ", you are not an adult.");
        }
    }
}