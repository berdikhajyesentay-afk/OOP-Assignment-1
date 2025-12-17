import java.util.Scanner;
public class Test {
    static int a, b, c = 0;
    public static void main (String [] args){
        Scanner obj = new Scanner(System.in);

        System.out.println("a: ");
        a = obj.nextInt();

        System.out.println("b: ");
        b = obj.nextInt();

        sum();

        System.out.println("Sum: " + c);

    }
    public static void sum() {
        c = a+b;
    }
}