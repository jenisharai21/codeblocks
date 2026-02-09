
// import java.util.Scanner;

// public class pattern2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter number of rows:");
//         int r= sc.nextInt();

//         for(int i=1; i<=r;i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

import java.util.Scanner;

class pattern2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter r:");
        int r= sc.nextInt();
        int i =1;
          while(i<=r){
            int j =1;
            while(j<=i){
               System.out.print("*");
               j++;
            }
            System.out.println();
            i++;
          }
    }
}