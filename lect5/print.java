import java.util.Scanner;

public class print{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr= new int[n];

        for(int i =0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array is : ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
//     public static void print(int n ){
//        int []arr= new int[n];
//         for(int i =0; i<n; i++){
//         System.out.println(arr[i]+ " ");
//        }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int n = sc.nextInt();
//         int[]arr=new int[n];
//         for(int i=0; i<n; i++){
//             arr[i]=sc.nextInt();
//         }
       
//     }

// }