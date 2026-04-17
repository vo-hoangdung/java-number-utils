import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println("Type: " + NumberUtils.checkNumber(n));

        if (NumberUtils.isPrime(n)) {
            System.out.println("Prime number");
        } else {
            System.out.println("Not prime");
        }
    }
}