package Eolymp;
import java.util.Scanner;

public class E8954 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        int n = console.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i<n; i++){
            arr[i] = console.nextInt();
        }

        for(int i = n - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");
        }
    }
}
