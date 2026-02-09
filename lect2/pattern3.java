
import java.util.Scanner;

// public class pattern3 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enetr row:");
//         int r = sc.nextInt();
//         for(int i=1; i<=r; i++){
//             for(int j = r; j>=i; j--){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//}


class pattern3{
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        System.out.println("enetr row:");
        int r = sc.nextInt();   
        int i=1;

        while(i<=r){
            int j = r;
            System.out.println("*");
            j--;
        }
        System.out.println();
        i++;
    }
}