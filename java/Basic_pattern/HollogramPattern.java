import java.util.*;
public class HollogramPattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows and columns:");
        int n = sc.nextInt(); // number of rows
        System.out.println("Enter number of columns:");
        int m = sc.nextInt(); // number of columns

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (i ==1 || i == n || j ==1 || j == m) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();

        }
    }
}