import java.util.Scanner;

public class oddoreven {
    public static void check(int a){
        if(a%2==0){
            System.out.println("Even ");
        }else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        check(a);
    }
}
