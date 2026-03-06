
import java.util.Scanner;

public class patternWhile {
 public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("enter number of rows:");
     int row = sc.nextInt();
     int i=1;
     while(i<=row){
        int j =1;
        while(j<=row){
            System.out.print("*");
            j++;
        }
        System.out.println();
        i++;
     }
 }   
}
