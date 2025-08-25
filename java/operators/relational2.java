public class relational2 {
    int age;   // instance variable

    public static void main(String[] args) {
        relational2 ujjwal = new relational2();
        relational2 Shlok = new relational2();

        ujjwal.age = 19;
        Shlok.age = 18;

        System.out.println("compare the ages between ujjwal and shlok.");
        System.out.println("ujjwal: " + ujjwal.age);
        System.out.println("Shlok: " + Shlok.age);
        // relational operators on instance variable
        System.out.println("ujjwal > Shlok : " + (ujjwal.age > Shlok.age));
        System.out.println("ujjwal < Shlok : " + (ujjwal.age < Shlok.age));
        System.out.println("ujjwal == Shlok : " + (ujjwal.age == Shlok.age));
        System.out.println("ujjwal != Shlok : " + (ujjwal.age != Shlok.age));
    }
}
