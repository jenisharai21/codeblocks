import java.util.Scanner;
public class mirrorpattern{
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter row:");
//         int r=sc.nextInt();
//         int i=1;
//         int star =1;
//         while(i<=(2*r-1)){   //for row
//                  int j=1;
//                  while(j<=star){   //for staar
//                     System.out.print("*");
//                     j++;
//                  }
//                  if(i<r){
//                     star++;
//                  }else{
//                     star--;
//                  }
//                  System.out.println( );
//                  i++;
//         }
//     }
// }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter row:");
        int n= sc.nextInt();
        int space = 1;
        int star =n-1;
        for (int i=1; i<=2*n-1; i++){
            for(int j=1; j<=star; j++){
                System.out.print("*");
            }
            for(int x=1; x<=space; x++ ){
                System.out.print(" ");
            }
            for(int k = 1; k<=star;k++){
             System.out.println("*");
            }
            System.out.println();
            if(i<n){
                star--;
                space+=2;
            }else{
                star++;
                space-=2;
            }
            System.out.println( );
        }       
    }
}