import java.util.Scanner;

public class productofarrayexceptitself {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[]arr=new int[n];

        int total=1;
        for(int i=0; i<n; i++){
           arr[i]=sc.nextInt();
        }
        for(int i=0; i<n; i++){
            total *=arr[i];
        }
        System.out.println("The total is:"+ total);

        for(int i=0; i<n; i++){
            arr[i]=total/arr[i];
        }
        System.out.println("The new array is:");
        for(int i=0; i<n; i++){
        System.out.println(arr[i]+" ");
        }
    }
}

    

