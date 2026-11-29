package Eolymp;
import java.util.Scanner;

public class E4817 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        while(console.hasNextInt()){
            int n = console.nextInt();
            int m = console.nextInt();

            System.out.println(2*(n + m) + " " + n*m);
        }

    }
}
