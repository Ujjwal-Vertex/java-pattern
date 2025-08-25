public class bitwise {
    public static void main(String[] args) {
        int a = 5, b = 10;
        System.out.println("Bitwise Operators:");
        System.out.println("a : " + a);
        System.out.println("b : " + b);
        System.out.println("a & b: " + (a & b)); // Bitwise AND
        System.out.println("a | b: " + (a | b)); // Bitwise OR
        System.out.println("a ^ b: " + (a ^ b)); // Bitwise XOR
        System.out.println("~a  : " + (~a));    // Bitwise NOT
        System.out.println("a << 2: " + (a << 2)); // Left shift
        System.out.println("b >> 2: " + (b >> 2)); // Right shift
    }
}
