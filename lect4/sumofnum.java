import java.util.Scanner;

// public class sumofnum {
//     public static void sum(int n ){
//         int sum =0;
//         for(int i =1; i<=n; i++){
//             sum+=i;
//         }
//         System.out.println(sum);
//     }
//     public static void main(String[] args) {
//         Scanner sc= new Scanner (System.in);
//         int n = sc.nextInt();
        
//          sum(n);
//     }
// }

public class sumofnum{
    public static int sum(int n ){
         int sum =0;
         for(int i=1; i<=n; i++){
            sum+=i;
         }
         return sum;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();

        int c = sum(n);
        System.out.println(c);
    }
}