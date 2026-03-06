import java.util.Scanner;

public class findelementonarray{
    public static int pick(int []arr){
        int n = arr.length;
         for(int i=1; i< n-1; i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+i]){
                return i;
            }
         }
         return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[]arr= new int[n];

        System.out.println("Enter elements on array:");
        for(int i =0; i<n ; i++){
            arr[i]=sc.nextInt();
        }

        int j = pick(arr);

            System.out.print(j+ " ");
        
    }
}