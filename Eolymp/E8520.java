package Eolymp;
import java.util.Scanner;

public class E8520 {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int x = console.nextInt();

        if (x >= 5){
            System.out.println(x + 7);
        }else{
            System.out.println(x*x -3*x +4);
        }
    }
}
